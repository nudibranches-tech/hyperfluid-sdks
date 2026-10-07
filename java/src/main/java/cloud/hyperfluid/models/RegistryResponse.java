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
 * The <code>registries</code> row returned by both the internal (operator) and external (UI)
 * registry routes. Defined once here to avoid the <code>RegistryResponse</code> / <code>
 * RegistryCrdResponse</code> split that previously existed across the bridge and external create
 * handlers — both structs had identical fields and identical <code>From&lt;domain::Registry&gt;
 * </code> impls. <code>is_ready</code> and <code>external_endpoint</code> are operator-synced
 * status fields (persisted via the internal <code>update_registry_status</code> endpoint). External
 * read handlers (list, get) serve these from the DB — never from the K8s API server (CLAUDE.md
 * operator architecture rule).
 *
 * <p>Referenced in both <code>InternalRegistriesApi</code> and <code>ExternalRegistriesApi</code>
 * OpenAPI component schemas; utoipa deduplicates by schema name so the single <code>
 * RegistryResponse</code> definition is emitted once in each generated spec.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegistryResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("external_endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalEndpoint = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("is_ready")
    private Boolean isReady;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("registry_base_domain")
    private String registryBaseDomain;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryResponse() {}

    private RegistryResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.externalEndpoint = builder.externalEndpoint;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.isReady = builder.isReady;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.registryBaseDomain = builder.registryBaseDomain;
        this.slug = builder.slug;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegistryResponse}.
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
        builder.externalEndpoint = externalEndpoint;
        builder.harborId = harborId;
        builder.id = id;
        builder.isReady = isReady;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.registryBaseDomain = registryBaseDomain;
        builder.slug = slug;
        builder.updatedAt = updatedAt;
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
     * The external registry host once the reconciler reconciles the Gateway/HTTPRoute — the per-org
     * subdomain <code>&lt;org&gt;.rg.&lt;base-domain&gt;</code> (ADR-0014 §Scoping amendment).
     * <code>None</code> until ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalEndpoint() {
        return externalEndpoint.asOptional();
    }

    /**
     * Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping).
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * <code>true</code> once the Registry reconciler stamps <code>Ready=True</code>.
     *
     * @return the value, never null
     */
    public Boolean isReady() {
        return Utils.required(isReady, "is_ready");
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code registry_base_domain} property.
     *
     * @return the value, never null
     */
    public String registryBaseDomain() {
        return Utils.required(registryBaseDomain, "registry_base_domain");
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
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        RegistryResponse that = (RegistryResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(externalEndpoint, that.externalEndpoint)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(isReady, that.isReady)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(registryBaseDomain, that.registryBaseDomain)
                && Objects.equals(slug, that.slug)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                externalEndpoint,
                harborId,
                id,
                isReady,
                name,
                organizationId,
                registryBaseDomain,
                slug,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RegistryResponse{"
                + "createdAt="
                + createdAt
                + ", externalEndpoint="
                + externalEndpoint
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", isReady="
                + isReady
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", registryBaseDomain="
                + registryBaseDomain
                + ", slug="
                + slug
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegistryResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> externalEndpoint = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private Boolean isReady;
        private String name;
        private UUID organizationId;
        private String registryBaseDomain;
        private String slug;
        private OffsetDateTime updatedAt;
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
         * The external registry host once the reconciler reconciles the Gateway/HTTPRoute — the
         * per-org subdomain <code>&lt;org&gt;.rg.&lt;base-domain&gt;</code> (ADR-0014 §Scoping
         * amendment). <code>None</code> until ready.
         *
         * @param externalEndpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalEndpoint(String externalEndpoint) {
            this.externalEndpoint = JsonField.ofNullable(externalEndpoint);
            return this;
        }

        /**
         * Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping).
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * <code>true</code> once the Registry reconciler stamps <code>Ready=True</code>.
         *
         * @param isReady the value
         * @return this builder
         */
        public Builder isReady(Boolean isReady) {
            this.isReady = isReady;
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code registry_base_domain} property.
         *
         * @param registryBaseDomain the value
         * @return this builder
         */
        public Builder registryBaseDomain(String registryBaseDomain) {
            this.registryBaseDomain = registryBaseDomain;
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
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code RegistryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegistryResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isReady, "is_ready");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(registryBaseDomain, "registry_base_domain");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(updatedAt, "updated_at");
            return new RegistryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegistryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegistryResponse fromJson(String json) {
        return Utils.parse(json, RegistryResponse.class);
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
