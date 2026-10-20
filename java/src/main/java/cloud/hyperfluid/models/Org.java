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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * An organization is a collection of [Users](super::user::User) and
 * [DataDocks](super::datadock::DataDock)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Org {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("external_s3_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalS3Endpoint = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("logs_retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> logsRetentionDays = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("slug")
    private String slug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Org() {}

    private Org(Builder builder) {
        this.createdAt = builder.createdAt;
        this.externalS3Endpoint = builder.externalS3Endpoint;
        this.id = builder.id;
        this.logsRetentionDays = builder.logsRetentionDays;
        this.name = builder.name;
        this.slug = builder.slug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Org}.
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
        builder.createdAt = createdAt;
        builder.externalS3Endpoint = externalS3Endpoint;
        builder.id = id;
        builder.logsRetentionDays = logsRetentionDays;
        builder.name = name;
        builder.slug = slug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * External HTTPS S3 endpoint for this org's shared object storage — s0's own external endpoint
     * (<code>https://&lt;slug&gt;.s3-gateway.&lt;domain&gt;</code>), set by the operator's
     * OrgStorage reconciler once it is published. <code>None</code> until provisioned. Never RGW's
     * (ADR-0048 Amendment 1 / decommission PR 7, decision 7, 2026-09-30: RGW has no external
     * endpoint at all any more).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalS3Endpoint() {
        return externalS3Endpoint.asOptional();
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
     * Per-organization logs retention, in days (ADR-0020). A query-time visibility clamp: the
     * console never surfaces logs older than this to the org's members. <code>None</code> = no
     * org-specific clamp (the org sees the full global window). When set, the valid range is <code>
     * 1..=30</code> (the global vlsingle disk retention, which stays global regardless of this
     * setting).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> logsRetentionDays() {
        return logsRetentionDays.asOptional();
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
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
        Org that = (Org) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(externalS3Endpoint, that.externalS3Endpoint)
                && Objects.equals(id, that.id)
                && Objects.equals(logsRetentionDays, that.logsRetentionDays)
                && Objects.equals(name, that.name)
                && Objects.equals(slug, that.slug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                externalS3Endpoint,
                id,
                logsRetentionDays,
                name,
                slug,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Org{"
                + "createdAt="
                + createdAt
                + ", externalS3Endpoint="
                + externalS3Endpoint
                + ", id="
                + id
                + ", logsRetentionDays="
                + logsRetentionDays
                + ", name="
                + name
                + ", slug="
                + slug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Org}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> externalS3Endpoint = JsonField.missing();
        private UUID id;
        private JsonField<Integer> logsRetentionDays = JsonField.missing();
        private String name;
        private String slug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * External HTTPS S3 endpoint for this org's shared object storage — s0's own external
         * endpoint (<code>https://&lt;slug&gt;.s3-gateway.&lt;domain&gt;</code>), set by the
         * operator's OrgStorage reconciler once it is published. <code>None</code> until
         * provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission PR 7, decision 7,
         * 2026-09-30: RGW has no external endpoint at all any more).
         *
         * @param externalS3Endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalS3Endpoint(String externalS3Endpoint) {
            this.externalS3Endpoint = JsonField.ofNullable(externalS3Endpoint);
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
         * Per-organization logs retention, in days (ADR-0020). A query-time visibility clamp: the
         * console never surfaces logs older than this to the org's members. <code>None</code> = no
         * org-specific clamp (the org sees the full global window). When set, the valid range is
         * <code>1..=30</code> (the global vlsingle disk retention, which stays global regardless of
         * this setting).
         *
         * @param logsRetentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logsRetentionDays(Integer logsRetentionDays) {
            this.logsRetentionDays = JsonField.ofNullable(logsRetentionDays);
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
         * The {@code Org}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Org build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(slug, "slug");
            return new Org(this);
        }
    }

    /**
     * Parse {@code json} as {@code Org}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Org fromJson(String json) {
        return Utils.parse(json, Org.class);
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
