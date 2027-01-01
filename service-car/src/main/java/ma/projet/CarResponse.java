package ma.projet;
public record CarResponse(Long id,String marque,String modele,String matricule,Long clientId,ClientDto client){
 public static CarResponse from(Car c,ClientDto client){return new CarResponse(c.id,c.marque,c.modele,c.matricule,c.clientId,client);}
}