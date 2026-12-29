// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressReviewItemDto {
    @JsonProperty("author_hint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> authorHint = JsonField.missing();

    @JsonProperty("harbor_id")
    private String harborId;

    @JsonProperty("harbor_slug")
    private String harborSlug;

    @JsonProperty("item")
    private EgressItemDto item;

    @JsonProperty("list_name")
    private String listName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressReviewItemDto() {}

    private EgressReviewItemDto(Builder builder) {
        this.authorHint = builder.authorHint;
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.item = builder.item;
        this.listName = builder.listName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressReviewItemDto}.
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
        builder.authorHint = authorHint;
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.item = item;
        builder.listName = listName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code author_hint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> authorHint() {
        return authorHint.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public String harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, never null
     */
    public String harborSlug() {
        return Utils.required(harborSlug, "harbor_slug");
    }

    /**
     * The {@code item} property.
     *
     * @return the value, never null
     */
    public EgressItemDto item() {
        return Utils.required(item, "item");
    }

    /**
     * The {@code list_name} property.
     *
     * @return the value, never null
     */
    public String listName() {
        return Utils.required(listName, "list_name");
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
        EgressReviewItemDto that = (EgressReviewItemDto) o;
        return Objects.equals(authorHint, that.authorHint)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(item, that.item)
                && Objects.equals(listName, that.listName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(authorHint, harborId, harborSlug, item, listName, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressReviewItemDto{"
                + "authorHint="
                + authorHint
                + ", harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", item="
                + item
                + ", listName="
                + listName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressReviewItemDto}. */
    public static final class Builder {
        private JsonField<String> authorHint = JsonField.missing();
        private String harborId;
        private String harborSlug;
        private EgressItemDto item;
        private String listName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code author_hint} property.
         *
         * @param authorHint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder authorHint(String authorHint) {
            this.authorHint = JsonField.ofNullable(authorHint);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(String harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = harborSlug;
            return this;
        }

        /**
         * The {@code item} property.
         *
         * @param item the value
         * @return this builder
         */
        public Builder item(EgressItemDto item) {
            this.item = item;
            return this;
        }

        /**
         * The {@code list_name} property.
         *
         * @param listName the value
         * @return this builder
         */
        public Builder listName(String listName) {
            this.listName = listName;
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
         * The {@code EgressReviewItemDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressReviewItemDto build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(harborSlug, "harbor_slug");
            Utils.checkRequired(item, "item");
            Utils.checkRequired(listName, "list_name");
            return new EgressReviewItemDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressReviewItemDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressReviewItemDto fromJson(String json) {
        return Utils.parse(json, EgressReviewItemDto.class);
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
