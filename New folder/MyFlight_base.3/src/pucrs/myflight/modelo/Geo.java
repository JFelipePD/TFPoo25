package pucrs.myflight.modelo;


public class Geo {
	private double latitude;
	private double longitude;
	
	public Geo(double latitude, double longitude) {
		this.latitude = latitude;
		this.longitude = longitude;
	}
	
	public double getLatitude() {
		return latitude;
	}
	
	public double getLongitude() {
		return longitude;
	}
	 static Geo poa = new Geo(-30.033056, -51.23);
	 static Geo NovaGeo = new Geo(-23.435556, -46.473056);



public double distancia(Geo outra) {
        Geo obj = new Geo(getLatitude(), getLongitude());
        return distancia(obj, outra);
        //return distancia(this, outra);
    }
    
    // Metodo de classe (static) para calcular
    // distancias entre dois objetos Geo informados
    public static double distancia(Geo poa, Geo NovaGeo) {
        double lat1 = Math.toRadians(poa.getLatitude());
        double lat2 = Math.toRadians(NovaGeo.getLatitude());
        double lon1 = Math.toRadians(poa.getLongitude());
        double lon2 = Math.toRadians(NovaGeo.getLongitude());
        
        double diflat = (lat1-lat2)/2;
        double diflon = (lon1-lon2)/2;
        
        double d = Math.pow(Math.sin(diflat),2)+
                   Math.pow(Math.sin(diflon),2)*
                   Math.cos(lat1) * Math.cos(lat2);
        
        d = 2 * 6371 * Math.asin(Math.sqrt(d));
                
        return d;  

    }   
    
public static void CalcCord(String[] args) {
	
		System.out.println("");
		System.out.println("Distancia POA-NovaGeo: " + distancia(poa, NovaGeo) + " km");
        
	
	
	
}
}