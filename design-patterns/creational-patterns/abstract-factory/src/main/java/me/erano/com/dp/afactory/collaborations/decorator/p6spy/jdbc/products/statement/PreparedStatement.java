package me.erano.com.dp.afactory.collaborations.decorator.p6spy.jdbc.products.statement;

// AbstractProduct -> java.sql.PreparedStatement
// Client SQL'i her sürücüde aynı şekilde, '?' placeholder'ları ile yazar.
// Bu SQL'in veritabanına nasıl gönderileceği ise ailenin (sürücünün) işidir.
public interface PreparedStatement {

    void setString(int parameterIndex, String value);

    void setInt(int parameterIndex, int value);

    void setBoolean(int parameterIndex, boolean value);

    // INSERT / UPDATE / DELETE çalıştırır, etkilenen satır sayısını döner.
    int executeUpdate();
}
