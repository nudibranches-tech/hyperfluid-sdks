// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasSearchResult {
    @JsonProperty("doc_id")
    private String docId;

    @JsonProperty("excerpt")
    private String excerpt;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("locale")
    private String locale;

    @JsonProperty("score")
    private Integer score;

    @JsonProperty("section_id")
    private String sectionId;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasSearchResult() {}

    private AtlasSearchResult(Builder builder) {
        this.docId = builder.docId;
        this.excerpt = builder.excerpt;
        this.kind = builder.kind;
        this.locale = builder.locale;
        this.score = builder.score;
        this.sectionId = builder.sectionId;
        this.summary = builder.summary;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasSearchResult}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.docId = docId;
        builder.excerpt = excerpt;
        builder.kind = kind;
        builder.locale = locale;
        builder.score = score;
        builder.sectionId = sectionId;
        builder.summary = summary;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code doc_id} property.
     *
     * @return the value, never null
     */
    public String docId() {
        return Utils.required(docId, "doc_id");
    }

    /**
     * The {@code excerpt} property.
     *
     * @return the value, never null
     */
    public String excerpt() {
        return Utils.required(excerpt, "excerpt");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, never null
     */
    public String locale() {
        return Utils.required(locale, "locale");
    }

    /**
     * The {@code score} property.
     *
     * @return the value, never null
     */
    public Integer score() {
        return Utils.required(score, "score");
    }

    /**
     * The {@code section_id} property.
     *
     * @return the value, never null
     */
    public String sectionId() {
        return Utils.required(sectionId, "section_id");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AtlasSearchResult that = (AtlasSearchResult) o;
        return Objects.equals(docId, that.docId)
                && Objects.equals(excerpt, that.excerpt)
                && Objects.equals(kind, that.kind)
                && Objects.equals(locale, that.locale)
                && Objects.equals(score, that.score)
                && Objects.equals(sectionId, that.sectionId)
                && Objects.equals(summary, that.summary)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                docId,
                excerpt,
                kind,
                locale,
                score,
                sectionId,
                summary,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasSearchResult{"
                + "docId="
                + docId
                + ", excerpt="
                + excerpt
                + ", kind="
                + kind
                + ", locale="
                + locale
                + ", score="
                + score
                + ", sectionId="
                + sectionId
                + ", summary="
                + summary
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasSearchResult}. */
    public static final class Builder {
        private String docId;
        private String excerpt;
        private String kind;
        private String locale;
        private Integer score;
        private String sectionId;
        private String summary;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code doc_id} property.
         *
         * @param docId the value
         * @return this builder
         */
        public Builder docId(String docId) {
            this.docId = docId;
            return this;
        }

        /**
         * The {@code excerpt} property.
         *
         * @param excerpt the value
         * @return this builder
         */
        public Builder excerpt(String excerpt) {
            this.excerpt = excerpt;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = locale;
            return this;
        }

        /**
         * The {@code score} property.
         *
         * @param score the value
         * @return this builder
         */
        public Builder score(Integer score) {
            this.score = score;
            return this;
        }

        /**
         * The {@code section_id} property.
         *
         * @param sectionId the value
         * @return this builder
         */
        public Builder sectionId(String sectionId) {
            this.sectionId = sectionId;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code AtlasSearchResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasSearchResult build() {
            Utils.checkRequired(docId, "doc_id");
            Utils.checkRequired(excerpt, "excerpt");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(locale, "locale");
            Utils.checkRequired(score, "score");
            Utils.checkRequired(sectionId, "section_id");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(title, "title");
            return new AtlasSearchResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasSearchResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasSearchResult fromJson(String json) {
        return Utils.parse(json, AtlasSearchResult.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
