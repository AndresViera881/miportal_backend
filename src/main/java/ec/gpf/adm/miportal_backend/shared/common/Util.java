package ec.gpf.adm.miportal_backend.shared.common;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTablasAmortizacionEntity;

import java.util.ArrayList;
import java.util.Calendar;

public class Util {
    public ArrayList<WfTablasAmortizacionEntity> generarTablaAmortizacion(Double capital, int plazo, Double interes){
        Double saldoCapital = capital;
        Calendar fechaCuota = Calendar.getInstance();
        Calendar fechaInicialCuota = Calendar.getInstance();
        Integer offsetMes = 0;
        Calendar fechaActual = Calendar.getInstance();
        fechaInicialCuota.clear();
        fechaInicialCuota.set(fechaActual.get(1), fechaActual.get(2), 27);
        fechaInicialCuota.add(2, offsetMes);
        fechaCuota.setTime(fechaInicialCuota.getTime());
        ArrayList<WfTablasAmortizacionEntity> tablaAmortizacion = new ArrayList();
        Double cuotaUnica = capital * interes * Math.pow(1.0 + interes, (double)plazo) / (Math.pow(1.0 + interes, (double)plazo) - 1.0);
        for(int i = 0; i < plazo; ++i) {
            WfTablasAmortizacionEntity cuota = new WfTablasAmortizacionEntity();
            fechaCuota.add(2, 1);
            Double valorInteres = saldoCapital * interes;
            Double valorAmortizacion = cuotaUnica - valorInteres;
            Double valorActual = cuotaUnica / Math.pow(1.0 + interes, (double)(i + 1));
            Double porcentajeMensual = valorAmortizacion / capital * 100.0;
            cuota.getId().setNumeroCuota((long)(i + 1));
            cuota.setFechaCuota(fechaCuota.getTime());
            cuota.setCapital(saldoCapital);
            cuota.setInteres(valorInteres);
            cuota.setAlicuota(cuotaUnica);
            cuota.setAmortizacion(valorAmortizacion);
            cuota.setValorActual(valorActual);
            cuota.setPorcentajeMensual(porcentajeMensual);
            saldoCapital = saldoCapital - valorAmortizacion;
            tablaAmortizacion.add(cuota);
        }
        return tablaAmortizacion;
    }
}
