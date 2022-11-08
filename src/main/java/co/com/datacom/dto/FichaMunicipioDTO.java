package co.com.datacom.dto;

import java.util.List;
import java.util.Map;

import co.com.datacom.entity.ActividadEconomica;
import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.entity.Finanza;
import co.com.datacom.entity.IndicadoresDeGestion;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.entity.Producto;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class FichaMunicipioDTO {
	
	private Long id;
	private String municipio;
	private String departamento;
	private String alcalde;
	private String extension;
	private String categoria;
	private double totalPoblacion;
	private double poblacionUrbana;
	private double poblacionRural;
	private String composicion;
	private double poblacionActiva;	
	private double poblacionInactiva;
	private Map<String, String> poblacionRango;
	private double poblacionIndigena;
	private double poblacionAfro;
	private String tasaNatalidad;
	private String tasaFecundidad;
	private double ipmUrbano;
	private double ipmRural;
	private double nbiUrbano;
	private double nbiRural;
	private double pcmUrbano;
	private double pcmRural;
	private double coberturaNeta;
	private double coberturaBruta;
	private double tasaAnalfabetismoUrbano;
	private double pruebaSaberMatematica;
	private double pruebaSaberLectura;
	private int viviendasUrbanas;
	private int viviendasRurales;
	private int hogaresUrbanos;
	private int hogaresRurales;
	private double deficitCualitativo;
	private double deficitCuantitativo;
	private double tasaHomicidios;
	private List<AdministracionPublica> secretarias;
	private List<Organizaciones> organizaciones;
	private List<Finanza> finanzas;
	private List<Producto> productos;
	private IndicadoresDeGestion indicadores;

}
