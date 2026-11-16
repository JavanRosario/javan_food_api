package com.javanfood.javanfood.domain.service.jasper;

import com.javanfood.javanfood.api.v1.dto.filters.VendaDiariaFilter;
import com.javanfood.javanfood.domain.exception.ReportException;
import com.javanfood.javanfood.domain.repository.queries.PedidoRepositoryQueries;
import com.javanfood.javanfood.domain.service.EstatisticasService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class PdfVendaReportService {

    private final EstatisticasService estatisticasService;

    public void emitirPdf(VendaDiariaFilter vendaDiariaFilter, HttpServletResponse httpServletResponse) {
        try {
            if (vendaDiariaFilter == null) {
                vendaDiariaFilter = new VendaDiariaFilter(null, null, null);
            }
            var inputStream = this.getClass().getResourceAsStream("/reports/Blank_A4_1.jrxml");
            var jasperReport = JasperCompileManager.compileReport(inputStream);
            var parametros = new HashMap<String, Object>();
            parametros.put("REPORT_LOCALE", new Locale("pt", "BR"));
            var vendasDiarias = estatisticasService.consultarVendas(vendaDiariaFilter);
            var dataSource = new JRBeanCollectionDataSource(vendasDiarias);

            var jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, dataSource);

            httpServletResponse.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=vendas-diarias-pdf");
            httpServletResponse.setContentType(MediaType.APPLICATION_PDF_VALUE);

            JasperExportManager.exportReportToPdfStream(jasperPrint, httpServletResponse.getOutputStream());

            httpServletResponse.getOutputStream().flush();
        } catch (Exception e) {
            throw new ReportException(e.getLocalizedMessage());
        }
    }
}
