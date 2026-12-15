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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What runs in an environment, read from its app (never from the release it should run).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunningApp {
    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("health_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> healthPath = JsonField.missing();

    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("image_repository")
    private String imageRepository;

    @JsonProperty("image_tag")
    private String imageTag;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("public")
    private Boolean public_;

    @JsonProperty("ready_changed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> readyChangedAt = JsonField.missing();

    @JsonProperty("ready_replicas")
    private Integer readyReplicas;

    @JsonProperty("replicas")
    private Integer replicas;

    @JsonProperty("volumes")
    private List<RunningVolume> volumes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunningApp() {}

    private RunningApp(Builder builder) {
        this.endpoint = builder.endpoint;
        this.healthPath = builder.healthPath;
        this.imageDigest = builder.imageDigest;
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.port = builder.port;
        this.public_ = builder.public_;
        this.readyChangedAt = builder.readyChangedAt;
        this.readyReplicas = builder.readyReplicas;
        this.replicas = builder.replicas;
        this.volumes = Utils.copyList(builder.volumes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunningApp}.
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
        builder.endpoint = endpoint;
        builder.healthPath = healthPath;
        builder.imageDigest = imageDigest;
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.port = port;
        builder.public_ = public_;
        builder.readyChangedAt = readyChangedAt;
        builder.readyReplicas = readyReplicas;
        builder.replicas = replicas;
        builder.volumes = Utils.mutableList(volumes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The platform URL of the app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * The {@code health_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> healthPath() {
        return healthPath.asOptional();
    }

    /**
     * The {@code image_digest} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * The {@code image_repository} property.
     *
     * @return the value, never null
     */
    public String imageRepository() {
        return Utils.required(imageRepository, "image_repository");
    }

    /**
     * The {@code image_tag} property.
     *
     * @return the value, never null
     */
    public String imageTag() {
        return Utils.required(imageTag, "image_tag");
    }

    /**
     * The primary port (<code>http</code>), else the first.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * The app is reachable from the internet.
     *
     * @return the value, never null
     */
    public Boolean public_() {
        return Utils.required(public_, "public");
    }

    /**
     * When the app last became ready or stopped being ready, as its status records it; absent when
     * it records none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> readyChangedAt() {
        return readyChangedAt.asOptional();
    }

    /**
     * The replicas that run its current spec and are ready.
     *
     * @return the value, never null
     */
    public Integer readyReplicas() {
        return Utils.required(readyReplicas, "ready_replicas");
    }

    /**
     * The replicas the app asks for.
     *
     * @return the value, never null
     */
    public Integer replicas() {
        return Utils.required(replicas, "replicas");
    }

    /**
     * The {@code volumes} property.
     *
     * @return the value, never null
     */
    public List<RunningVolume> volumes() {
        return Utils.required(volumes, "volumes");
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
        RunningApp that = (RunningApp) o;
        return Objects.equals(endpoint, that.endpoint)
                && Objects.equals(healthPath, that.healthPath)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(port, that.port)
                && Objects.equals(public_, that.public_)
                && Objects.equals(readyChangedAt, that.readyChangedAt)
                && Objects.equals(readyReplicas, that.readyReplicas)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(volumes, that.volumes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                endpoint,
                healthPath,
                imageDigest,
                imageRepository,
                imageTag,
                port,
                public_,
                readyChangedAt,
                readyReplicas,
                replicas,
                volumes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RunningApp{"
                + "endpoint="
                + endpoint
                + ", healthPath="
                + healthPath
                + ", imageDigest="
                + imageDigest
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", port="
                + port
                + ", public_="
                + public_
                + ", readyChangedAt="
                + readyChangedAt
                + ", readyReplicas="
                + readyReplicas
                + ", replicas="
                + replicas
                + ", volumes="
                + volumes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunningApp}. */
    public static final class Builder {
        private JsonField<String> endpoint = JsonField.missing();
        private JsonField<String> healthPath = JsonField.missing();
        private JsonField<String> imageDigest = JsonField.missing();
        private String imageRepository;
        private String imageTag;
        private JsonField<Integer> port = JsonField.missing();
        private Boolean public_;
        private JsonField<OffsetDateTime> readyChangedAt = JsonField.missing();
        private Integer readyReplicas;
        private Integer replicas;
        private List<RunningVolume> volumes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The platform URL of the app.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * The {@code health_path} property.
         *
         * @param healthPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder healthPath(String healthPath) {
            this.healthPath = JsonField.ofNullable(healthPath);
            return this;
        }

        /**
         * The {@code image_digest} property.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * The {@code image_repository} property.
         *
         * @param imageRepository the value
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = imageRepository;
            return this;
        }

        /**
         * The {@code image_tag} property.
         *
         * @param imageTag the value
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = imageTag;
            return this;
        }

        /**
         * The primary port (<code>http</code>), else the first.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * The app is reachable from the internet.
         *
         * @param public_ the value
         * @return this builder
         */
        public Builder public_(Boolean public_) {
            this.public_ = public_;
            return this;
        }

        /**
         * When the app last became ready or stopped being ready, as its status records it; absent
         * when it records none.
         *
         * @param readyChangedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readyChangedAt(OffsetDateTime readyChangedAt) {
            this.readyChangedAt = JsonField.ofNullable(readyChangedAt);
            return this;
        }

        /**
         * The replicas that run its current spec and are ready.
         *
         * @param readyReplicas the value
         * @return this builder
         */
        public Builder readyReplicas(Integer readyReplicas) {
            this.readyReplicas = readyReplicas;
            return this;
        }

        /**
         * The replicas the app asks for.
         *
         * @param replicas the value
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = replicas;
            return this;
        }

        /**
         * The {@code volumes} property.
         *
         * @param volumes the value
         * @return this builder
         */
        public Builder volumes(List<RunningVolume> volumes) {
            this.volumes = Utils.mutableList(volumes);
            return this;
        }

        /**
         * Adds an item to {@code volumes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVolumesItem(RunningVolume item) {
            if (this.volumes == null) {
                this.volumes = new ArrayList<>();
            }
            this.volumes.add(item);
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
         * The {@code RunningApp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunningApp build() {
            Utils.checkRequired(imageRepository, "image_repository");
            Utils.checkRequired(imageTag, "image_tag");
            Utils.checkRequired(public_, "public");
            Utils.checkRequired(readyReplicas, "ready_replicas");
            Utils.checkRequired(replicas, "replicas");
            Utils.checkRequired(volumes, "volumes");
            return new RunningApp(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunningApp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunningApp fromJson(String json) {
        return Utils.parse(json, RunningApp.class);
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
