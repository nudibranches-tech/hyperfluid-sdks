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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProductSummary {
    @JsonProperty("coverage")
    private Coverage coverage;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("needs_owner")
    private Boolean needsOwner;

    @JsonProperty("open_work")
    private Integer openWork;

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> owner = JsonField.missing();

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentId = JsonField.missing();

    @JsonProperty("production")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PinnedRelease> production = JsonField.missing();

    @JsonProperty("production_release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> productionRelease = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("staging")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PinnedRelease> staging = JsonField.missing();

    @JsonProperty("staging_release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> stagingRelease = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProductSummary() {}

    private ProductSummary(Builder builder) {
        this.coverage = builder.coverage;
        this.id = builder.id;
        this.name = builder.name;
        this.needsOwner = builder.needsOwner;
        this.openWork = builder.openWork;
        this.owner = builder.owner;
        this.parentId = builder.parentId;
        this.production = builder.production;
        this.productionRelease = builder.productionRelease;
        this.slug = builder.slug;
        this.staging = builder.staging;
        this.stagingRelease = builder.stagingRelease;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProductSummary}.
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
        builder.coverage = coverage;
        builder.id = id;
        builder.name = name;
        builder.needsOwner = needsOwner;
        builder.openWork = openWork;
        builder.owner = owner;
        builder.parentId = parentId;
        builder.production = production;
        builder.productionRelease = productionRelease;
        builder.slug = slug;
        builder.staging = staging;
        builder.stagingRelease = stagingRelease;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coverage} property.
     *
     * @return the value, never null
     */
    public Coverage coverage() {
        return Utils.required(coverage, "coverage");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code needs_owner} property.
     *
     * @return the value, never null
     */
    public Boolean needsOwner() {
        return Utils.required(needsOwner, "needs_owner");
    }

    /**
     * The Changes still in progress: drafts, Changes in review, and applied Changes whose code
     * Production does not run yet.
     *
     * @return the value, never null
     */
    public Integer openWork() {
        return Utils.required(openWork, "open_work");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> owner() {
        return owner.asOptional();
    }

    /**
     * The group the product sits in; absent at the root.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentId() {
        return parentId.asOptional();
    }

    /**
     * The {@code production} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PinnedRelease> production() {
        return production.asOptional();
    }

    /**
     * The {@code production_release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> productionRelease() {
        return productionRelease.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code staging} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PinnedRelease> staging() {
        return staging.asOptional();
    }

    /**
     * The {@code staging_release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> stagingRelease() {
        return stagingRelease.asOptional();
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
        ProductSummary that = (ProductSummary) o;
        return Objects.equals(coverage, that.coverage)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(needsOwner, that.needsOwner)
                && Objects.equals(openWork, that.openWork)
                && Objects.equals(owner, that.owner)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(production, that.production)
                && Objects.equals(productionRelease, that.productionRelease)
                && Objects.equals(slug, that.slug)
                && Objects.equals(staging, that.staging)
                && Objects.equals(stagingRelease, that.stagingRelease)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                coverage,
                id,
                name,
                needsOwner,
                openWork,
                owner,
                parentId,
                production,
                productionRelease,
                slug,
                staging,
                stagingRelease,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProductSummary{"
                + "coverage="
                + coverage
                + ", id="
                + id
                + ", name="
                + name
                + ", needsOwner="
                + needsOwner
                + ", openWork="
                + openWork
                + ", owner="
                + owner
                + ", parentId="
                + parentId
                + ", production="
                + production
                + ", productionRelease="
                + productionRelease
                + ", slug="
                + slug
                + ", staging="
                + staging
                + ", stagingRelease="
                + stagingRelease
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProductSummary}. */
    public static final class Builder {
        private Coverage coverage;
        private UUID id;
        private String name;
        private Boolean needsOwner;
        private Integer openWork;
        private JsonField<Team> owner = JsonField.missing();
        private JsonField<UUID> parentId = JsonField.missing();
        private JsonField<PinnedRelease> production = JsonField.missing();
        private JsonField<Integer> productionRelease = JsonField.missing();
        private String slug;
        private JsonField<PinnedRelease> staging = JsonField.missing();
        private JsonField<Integer> stagingRelease = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coverage} property.
         *
         * @param coverage the value
         * @return this builder
         */
        public Builder coverage(Coverage coverage) {
            this.coverage = coverage;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code needs_owner} property.
         *
         * @param needsOwner the value
         * @return this builder
         */
        public Builder needsOwner(Boolean needsOwner) {
            this.needsOwner = needsOwner;
            return this;
        }

        /**
         * The Changes still in progress: drafts, Changes in review, and applied Changes whose code
         * Production does not run yet.
         *
         * @param openWork the value
         * @return this builder
         */
        public Builder openWork(Integer openWork) {
            this.openWork = openWork;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(Team owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * The group the product sits in; absent at the root.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(UUID parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * The {@code production} property.
         *
         * @param production the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder production(PinnedRelease production) {
            this.production = JsonField.ofNullable(production);
            return this;
        }

        /**
         * The {@code production_release} property.
         *
         * @param productionRelease the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productionRelease(Integer productionRelease) {
            this.productionRelease = JsonField.ofNullable(productionRelease);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code staging} property.
         *
         * @param staging the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder staging(PinnedRelease staging) {
            this.staging = JsonField.ofNullable(staging);
            return this;
        }

        /**
         * The {@code staging_release} property.
         *
         * @param stagingRelease the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stagingRelease(Integer stagingRelease) {
            this.stagingRelease = JsonField.ofNullable(stagingRelease);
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
         * The {@code ProductSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProductSummary build() {
            Utils.checkRequired(coverage, "coverage");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(needsOwner, "needs_owner");
            Utils.checkRequired(openWork, "open_work");
            Utils.checkRequired(slug, "slug");
            return new ProductSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProductSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProductSummary fromJson(String json) {
        return Utils.parse(json, ProductSummary.class);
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
