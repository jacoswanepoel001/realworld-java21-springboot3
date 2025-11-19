package io.zhc1.realworld.model;

public final class TestArticle extends Article {
    private final Integer id;

    public TestArticle(
            Integer id, User author, String title, String description, String content, String coverImageUrl) {
        super(author, title, description, content, coverImageUrl);
        this.id = id;
    }

    @Override
    public Integer getId() {
        return id;
    }
}
