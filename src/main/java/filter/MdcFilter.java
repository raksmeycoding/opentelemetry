//package filter;
//
//
//import io.opentelemetry.api.trace.Span;
//import jakarta.servlet.*;
//import org.slf4j.MDC;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
//@Component
//public class MdcFilter implements Filter {
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//
//        try {
//            Span currentSpan = Span.current();
//            if (currentSpan != null && currentSpan.getSpanContext().isValid()) {
//                MDC.put("traceId", currentSpan.getSpanContext().getTraceId());
//                MDC.put("spanId", currentSpan.getSpanContext().getSpanId());
//            }
//
//            chain.doFilter(request, response);
//        } finally {
//            MDC.clear();
//        }
//    }
//}