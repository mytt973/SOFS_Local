package fr.shoto.sofs.entity;

public interface IPlayerS {
    void active (String named);//desactive ifPresent et active la new(get on db)
    void desactive();//save avent de desactiver
    void destroy();//clear puis send un vide le supp
    Structuration getOn()throws Exception;//return on

    void save();//send to db via l instance
}
