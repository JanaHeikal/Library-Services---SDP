package model;

import java.util.LinkedHashMap;
import java.util.Map;


public class MemberRegistry {

    private final Map<String, Member> members = new LinkedHashMap<>();

    public void register(Member m) {
        if (members.containsKey(m.getId())) {
            throw new LibraryException("Member id already exists: " + m.getId());
        }
        members.put(m.getId(), m);
    }

    public Member find(String id) {
        Member m = members.get(id);
        if (m == null) {
            throw new LibraryException("Unknown member: " + id);
        }
        return m;
    }
}
