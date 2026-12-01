package reporte;

public interface VisitorReporte {
    public void visitarServicioMasReservado(ReporteServicioMasReservado reporte);

    public void visitarOcupacion(ReporteOcupacion reporte);

    public void visitarExposicionProveedores(ReporteExposicionProveedores reporte);
}
