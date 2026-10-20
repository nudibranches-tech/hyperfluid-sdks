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

/**
 * Response for <code>POST /api/v1/harbors/{harbor_id}/sql-engine/enable</code>.
 *
 * <p>Returned immediately after the CRDs are applied; the operator reconciles asynchronously.
 * <code>catalog_name</code> is <code>null</code> when <code>seed_demo_catalog</code> was <code>
 * false</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnableSqlEngineResponse {
    @JsonProperty("catalog_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> catalogName = JsonField.missing();

    @JsonProperty("data_dock_slug")
    private String dataDockSlug;

    @JsonProperty("demo_bucket_conflict")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> demoBucketConflict = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnableSqlEngineResponse() {}

    private EnableSqlEngineResponse(Builder builder) {
        this.catalogName = builder.catalogName;
        this.dataDockSlug = builder.dataDockSlug;
        this.demoBucketConflict = builder.demoBucketConflict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnableSqlEngineResponse}.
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
        builder.catalogName = catalogName;
        builder.dataDockSlug = dataDockSlug;
        builder.demoBucketConflict = demoBucketConflict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the Iceberg catalog CRD that was created, or <code>null</code> when <code>
     * seed_demo_catalog</code> was <code>false</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> catalogName() {
        return catalogName.asOptional();
    }

    /**
     * Slug of the DataDock CRD that was created.
     *
     * @return the value, never null
     */
    public String dataDockSlug() {
        return Utils.required(dataDockSlug, "data_dock_slug");
    }

    /**
     * ADR-0048 D6/P10: set when the demo bucket name is already taken by a DIFFERENT (harbor, zone)
     * — the slug of the harbor that actually owns it. The demo catalog is skipped (no catalog,
     * best-effort), but the <code>/enable</code> call itself still succeeds. <code>null</code> on a
     * clean create, or on an idempotent re-run of this harbor's own <code>default</code>-zone demo
     * bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> demoBucketConflict() {
        return demoBucketConflict.asOptional();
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
        EnableSqlEngineResponse that = (EnableSqlEngineResponse) o;
        return Objects.equals(catalogName, that.catalogName)
                && Objects.equals(dataDockSlug, that.dataDockSlug)
                && Objects.equals(demoBucketConflict, that.demoBucketConflict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogName, dataDockSlug, demoBucketConflict, additionalProperties);
    }

    @Override
    public String toString() {
        return "EnableSqlEngineResponse{"
                + "catalogName="
                + catalogName
                + ", dataDockSlug="
                + dataDockSlug
                + ", demoBucketConflict="
                + demoBucketConflict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnableSqlEngineResponse}. */
    public static final class Builder {
        private JsonField<String> catalogName = JsonField.missing();
        private String dataDockSlug;
        private JsonField<String> demoBucketConflict = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the Iceberg catalog CRD that was created, or <code>null</code> when <code>
         * seed_demo_catalog</code> was <code>false</code>.
         *
         * @param catalogName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = JsonField.ofNullable(catalogName);
            return this;
        }

        /**
         * Slug of the DataDock CRD that was created.
         *
         * @param dataDockSlug the value
         * @return this builder
         */
        public Builder dataDockSlug(String dataDockSlug) {
            this.dataDockSlug = dataDockSlug;
            return this;
        }

        /**
         * ADR-0048 D6/P10: set when the demo bucket name is already taken by a DIFFERENT (harbor,
         * zone) — the slug of the harbor that actually owns it. The demo catalog is skipped (no
         * catalog, best-effort), but the <code>/enable</code> call itself still succeeds. <code>
         * null</code> on a clean create, or on an idempotent re-run of this harbor's own <code>
         * default</code>-zone demo bucket.
         *
         * @param demoBucketConflict the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder demoBucketConflict(String demoBucketConflict) {
            this.demoBucketConflict = JsonField.ofNullable(demoBucketConflict);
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
         * The {@code EnableSqlEngineResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnableSqlEngineResponse build() {
            Utils.checkRequired(dataDockSlug, "data_dock_slug");
            return new EnableSqlEngineResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnableSqlEngineResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnableSqlEngineResponse fromJson(String json) {
        return Utils.parse(json, EnableSqlEngineResponse.class);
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
