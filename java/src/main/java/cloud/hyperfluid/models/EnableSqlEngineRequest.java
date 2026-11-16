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
 * Request body for <code>POST /api/v1/harbors/{harbor_id}/sql-engine/enable</code>.
 *
 * <p>Creates a TrinoInternal DataDock CRD and (optionally) a demo Iceberg catalog + backing
 * HFBucket in one declarative shot. Returns immediately; the operator reconciles all three CRDs in
 * dependency order without any synchronous wait from the console.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnableSqlEngineRequest {
    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("catalog_name")
    private String catalogName;

    @JsonProperty("expose_to_internet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposeToInternet = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("seed_demo_catalog")
    private Boolean seedDemoCatalog;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeBackend = JsonField.missing();

    @JsonProperty("worker_replicas")
    private Integer workerReplicas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnableSqlEngineRequest() {}

    private EnableSqlEngineRequest(Builder builder) {
        this.bucketName = builder.bucketName;
        this.catalogName = builder.catalogName;
        this.exposeToInternet = builder.exposeToInternet;
        this.name = builder.name;
        this.seedDemoCatalog = builder.seedDemoCatalog;
        this.slug = builder.slug;
        this.volumeBackend = builder.volumeBackend;
        this.workerReplicas = builder.workerReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnableSqlEngineRequest}.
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
        builder.bucketName = bucketName;
        builder.catalogName = catalogName;
        builder.exposeToInternet = exposeToInternet;
        builder.name = name;
        builder.seedDemoCatalog = seedDemoCatalog;
        builder.slug = slug;
        builder.volumeBackend = volumeBackend;
        builder.workerReplicas = workerReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when <code>
     * seed_demo_catalog = true</code>). Defaults to the environment's own <code>
     * "&lt;environment slug&gt;-demo-iceberg"</code>, under the organization prefix on an <code>s3
     * </code> zone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
    }

    /**
     * Name of the Iceberg catalog to create (only used when <code>seed_demo_catalog = true</code>).
     * Defaults to <code>"demo_iceberg"</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> catalogName() {
        return Optional.ofNullable(catalogName);
    }

    /**
     * Whether the operator publishes an internet-facing Ingress in front of the new cluster's Trino
     * coordinator.
     *
     * <p>Absent (the default) leaves <code>spec.config.expose_to_internet</code> out of the
     * DataDock CR entirely, so the operator resolves the platform default — exposed — at reconcile
     * time and the resolved value is never frozen into the spec (CLAUDE.md). <code>false</code>
     * creates the cluster private: Trino is reachable in-cluster only (Bifrost, Petite Requête,
     * pipelines), with no public route ever published, which is why this belongs on the create call
     * rather than a follow-up <code>PUT .../internet-exposure</code> that would race the first
     * reconcile. Flippable afterwards from that same endpoint.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposeToInternet() {
        return exposeToInternet.asOptional();
    }

    /**
     * Display name for the Trino cluster.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion scaffold
     * enabled. Both are idempotent (409 = already exists is treated as success). Defaults to false.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> seedDemoCatalog() {
        return Optional.ofNullable(seedDemoCatalog);
    }

    /**
     * K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as the
     * <code>data_dock_ref</code> in the TrinoCatalog.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * Volume backend (a <code>VolumeBackend</code> id, from <code>
     * GET /organizations/{id}/volume-backends?product=Trino</code>) the cluster's Trino volume sits
     * on. Absent, the platform resolves the default when the cluster is reconciled and nothing is
     * stored in the DataDock spec. <code>403</code> when the backend is not granted to the
     * environment, <code>422</code> when it is not ready or cannot serve a <code>ReadWriteOnce
     * </code> filesystem volume.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeBackend() {
        return volumeBackend.asOptional();
    }

    /**
     * Number of Trino worker replicas. Clamped to ≥1. Defaults to 2.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> workerReplicas() {
        return Optional.ofNullable(workerReplicas);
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
        EnableSqlEngineRequest that = (EnableSqlEngineRequest) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(catalogName, that.catalogName)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(name, that.name)
                && Objects.equals(seedDemoCatalog, that.seedDemoCatalog)
                && Objects.equals(slug, that.slug)
                && Objects.equals(volumeBackend, that.volumeBackend)
                && Objects.equals(workerReplicas, that.workerReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                catalogName,
                exposeToInternet,
                name,
                seedDemoCatalog,
                slug,
                volumeBackend,
                workerReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EnableSqlEngineRequest{"
                + "bucketName="
                + bucketName
                + ", catalogName="
                + catalogName
                + ", exposeToInternet="
                + exposeToInternet
                + ", name="
                + name
                + ", seedDemoCatalog="
                + seedDemoCatalog
                + ", slug="
                + slug
                + ", volumeBackend="
                + volumeBackend
                + ", workerReplicas="
                + workerReplicas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnableSqlEngineRequest}. */
    public static final class Builder {
        private JsonField<String> bucketName = JsonField.missing();
        private String catalogName;
        private JsonField<Boolean> exposeToInternet = JsonField.missing();
        private String name;
        private Boolean seedDemoCatalog;
        private String slug;
        private JsonField<String> volumeBackend = JsonField.missing();
        private Integer workerReplicas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when <code>
         * seed_demo_catalog = true</code>). Defaults to the environment's own <code>
         * "&lt;environment slug&gt;-demo-iceberg"</code>, under the organization prefix on an
         * <code>s3</code> zone.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
            return this;
        }

        /**
         * Name of the Iceberg catalog to create (only used when <code>seed_demo_catalog = true
         * </code>). Defaults to <code>"demo_iceberg"</code>.
         *
         * @param catalogName the value
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * Whether the operator publishes an internet-facing Ingress in front of the new cluster's
         * Trino coordinator.
         *
         * <p>Absent (the default) leaves <code>spec.config.expose_to_internet</code> out of the
         * DataDock CR entirely, so the operator resolves the platform default — exposed — at
         * reconcile time and the resolved value is never frozen into the spec (CLAUDE.md). <code>
         * false</code> creates the cluster private: Trino is reachable in-cluster only (Bifrost,
         * Petite Requête, pipelines), with no public route ever published, which is why this
         * belongs on the create call rather than a follow-up <code>PUT .../internet-exposure</code>
         * that would race the first reconcile. Flippable afterwards from that same endpoint.
         *
         * @param exposeToInternet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = JsonField.ofNullable(exposeToInternet);
            return this;
        }

        /**
         * Display name for the Trino cluster.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion
         * scaffold enabled. Both are idempotent (409 = already exists is treated as success).
         * Defaults to false.
         *
         * @param seedDemoCatalog the value
         * @return this builder
         */
        public Builder seedDemoCatalog(Boolean seedDemoCatalog) {
            this.seedDemoCatalog = seedDemoCatalog;
            return this;
        }

        /**
         * K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as
         * the <code>data_dock_ref</code> in the TrinoCatalog.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * Volume backend (a <code>VolumeBackend</code> id, from <code>
         * GET /organizations/{id}/volume-backends?product=Trino</code>) the cluster's Trino volume
         * sits on. Absent, the platform resolves the default when the cluster is reconciled and
         * nothing is stored in the DataDock spec. <code>403</code> when the backend is not granted
         * to the environment, <code>422</code> when it is not ready or cannot serve a <code>
         * ReadWriteOnce</code> filesystem volume.
         *
         * @param volumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackend(String volumeBackend) {
            this.volumeBackend = JsonField.ofNullable(volumeBackend);
            return this;
        }

        /**
         * Number of Trino worker replicas. Clamped to ≥1. Defaults to 2.
         *
         * @param workerReplicas the value
         * @return this builder
         */
        public Builder workerReplicas(Integer workerReplicas) {
            this.workerReplicas = workerReplicas;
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
         * The {@code EnableSqlEngineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnableSqlEngineRequest build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(slug, "slug");
            return new EnableSqlEngineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnableSqlEngineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnableSqlEngineRequest fromJson(String json) {
        return Utils.parse(json, EnableSqlEngineRequest.class);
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
