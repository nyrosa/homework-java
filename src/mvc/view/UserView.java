package mvc.view;

import mvc.model.User;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class UserView {

    private static void printTable(List<User> users){
        Table table = new Table(6, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
        String[] menu = {
                "ID", "UUID", "Name", "Email", "Password", "Profile"
        };
        for (String a : menu){
            table.addCell(a);
        }
        for (User u: users){
            table.addCell(u.getId().toString());
            table.addCell(u.getUuid());
            table.addCell(u.getName());
            table.addCell(u.getEmail());
            table.addCell(u.getProfile());

        }
        System.out.println(table.render());


    }

}