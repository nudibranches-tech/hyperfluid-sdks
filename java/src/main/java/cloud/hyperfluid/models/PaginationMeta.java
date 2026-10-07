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
public final class PaginationMeta {
    @JsonProperty("current_page")
    private Integer currentPage;

    @JsonProperty("first_page")
    private Integer firstPage;

    @JsonProperty("first_page_url")
    private String firstPageUrl;

    @JsonProperty("last_page")
    private Integer lastPage;

    @JsonProperty("last_page_url")
    private String lastPageUrl;

    @JsonProperty("next_page")
    private Integer nextPage;

    @JsonProperty("next_page_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextPageUrl = JsonField.missing();

    @JsonProperty("per_page")
    private Integer perPage;

    @JsonProperty("previous_page_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> previousPageUrl = JsonField.missing();

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PaginationMeta() {}

    private PaginationMeta(Builder builder) {
        this.currentPage = builder.currentPage;
        this.firstPage = builder.firstPage;
        this.firstPageUrl = builder.firstPageUrl;
        this.lastPage = builder.lastPage;
        this.lastPageUrl = builder.lastPageUrl;
        this.nextPage = builder.nextPage;
        this.nextPageUrl = builder.nextPageUrl;
        this.perPage = builder.perPage;
        this.previousPageUrl = builder.previousPageUrl;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PaginationMeta}.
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
        builder.currentPage = currentPage;
        builder.firstPage = firstPage;
        builder.firstPageUrl = firstPageUrl;
        builder.lastPage = lastPage;
        builder.lastPageUrl = lastPageUrl;
        builder.nextPage = nextPage;
        builder.nextPageUrl = nextPageUrl;
        builder.perPage = perPage;
        builder.previousPageUrl = previousPageUrl;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current_page} property.
     *
     * @return the value, never null
     */
    public Integer currentPage() {
        return Utils.required(currentPage, "current_page");
    }

    /**
     * The {@code first_page} property.
     *
     * @return the value, never null
     */
    public Integer firstPage() {
        return Utils.required(firstPage, "first_page");
    }

    /**
     * The {@code first_page_url} property.
     *
     * @return the value, never null
     */
    public String firstPageUrl() {
        return Utils.required(firstPageUrl, "first_page_url");
    }

    /**
     * The {@code last_page} property.
     *
     * @return the value, never null
     */
    public Integer lastPage() {
        return Utils.required(lastPage, "last_page");
    }

    /**
     * The {@code last_page_url} property.
     *
     * @return the value, never null
     */
    public String lastPageUrl() {
        return Utils.required(lastPageUrl, "last_page_url");
    }

    /**
     * The {@code next_page} property.
     *
     * @return the value, never null
     */
    public Integer nextPage() {
        return Utils.required(nextPage, "next_page");
    }

    /**
     * The {@code next_page_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextPageUrl() {
        return nextPageUrl.asOptional();
    }

    /**
     * The {@code per_page} property.
     *
     * @return the value, never null
     */
    public Integer perPage() {
        return Utils.required(perPage, "per_page");
    }

    /**
     * The {@code previous_page_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> previousPageUrl() {
        return previousPageUrl.asOptional();
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        PaginationMeta that = (PaginationMeta) o;
        return Objects.equals(currentPage, that.currentPage)
                && Objects.equals(firstPage, that.firstPage)
                && Objects.equals(firstPageUrl, that.firstPageUrl)
                && Objects.equals(lastPage, that.lastPage)
                && Objects.equals(lastPageUrl, that.lastPageUrl)
                && Objects.equals(nextPage, that.nextPage)
                && Objects.equals(nextPageUrl, that.nextPageUrl)
                && Objects.equals(perPage, that.perPage)
                && Objects.equals(previousPageUrl, that.previousPageUrl)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currentPage,
                firstPage,
                firstPageUrl,
                lastPage,
                lastPageUrl,
                nextPage,
                nextPageUrl,
                perPage,
                previousPageUrl,
                total,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PaginationMeta{"
                + "currentPage="
                + currentPage
                + ", firstPage="
                + firstPage
                + ", firstPageUrl="
                + firstPageUrl
                + ", lastPage="
                + lastPage
                + ", lastPageUrl="
                + lastPageUrl
                + ", nextPage="
                + nextPage
                + ", nextPageUrl="
                + nextPageUrl
                + ", perPage="
                + perPage
                + ", previousPageUrl="
                + previousPageUrl
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PaginationMeta}. */
    public static final class Builder {
        private Integer currentPage;
        private Integer firstPage;
        private String firstPageUrl;
        private Integer lastPage;
        private String lastPageUrl;
        private Integer nextPage;
        private JsonField<String> nextPageUrl = JsonField.missing();
        private Integer perPage;
        private JsonField<String> previousPageUrl = JsonField.missing();
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current_page} property.
         *
         * @param currentPage the value
         * @return this builder
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * The {@code first_page} property.
         *
         * @param firstPage the value
         * @return this builder
         */
        public Builder firstPage(Integer firstPage) {
            this.firstPage = firstPage;
            return this;
        }

        /**
         * The {@code first_page_url} property.
         *
         * @param firstPageUrl the value
         * @return this builder
         */
        public Builder firstPageUrl(String firstPageUrl) {
            this.firstPageUrl = firstPageUrl;
            return this;
        }

        /**
         * The {@code last_page} property.
         *
         * @param lastPage the value
         * @return this builder
         */
        public Builder lastPage(Integer lastPage) {
            this.lastPage = lastPage;
            return this;
        }

        /**
         * The {@code last_page_url} property.
         *
         * @param lastPageUrl the value
         * @return this builder
         */
        public Builder lastPageUrl(String lastPageUrl) {
            this.lastPageUrl = lastPageUrl;
            return this;
        }

        /**
         * The {@code next_page} property.
         *
         * @param nextPage the value
         * @return this builder
         */
        public Builder nextPage(Integer nextPage) {
            this.nextPage = nextPage;
            return this;
        }

        /**
         * The {@code next_page_url} property.
         *
         * @param nextPageUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextPageUrl(String nextPageUrl) {
            this.nextPageUrl = JsonField.ofNullable(nextPageUrl);
            return this;
        }

        /**
         * The {@code per_page} property.
         *
         * @param perPage the value
         * @return this builder
         */
        public Builder perPage(Integer perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * The {@code previous_page_url} property.
         *
         * @param previousPageUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousPageUrl(String previousPageUrl) {
            this.previousPageUrl = JsonField.ofNullable(previousPageUrl);
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code PaginationMeta}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PaginationMeta build() {
            Utils.checkRequired(currentPage, "current_page");
            Utils.checkRequired(firstPage, "first_page");
            Utils.checkRequired(firstPageUrl, "first_page_url");
            Utils.checkRequired(lastPage, "last_page");
            Utils.checkRequired(lastPageUrl, "last_page_url");
            Utils.checkRequired(nextPage, "next_page");
            Utils.checkRequired(perPage, "per_page");
            Utils.checkRequired(total, "total");
            return new PaginationMeta(this);
        }
    }

    /**
     * Parse {@code json} as {@code PaginationMeta}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PaginationMeta fromJson(String json) {
        return Utils.parse(json, PaginationMeta.class);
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
