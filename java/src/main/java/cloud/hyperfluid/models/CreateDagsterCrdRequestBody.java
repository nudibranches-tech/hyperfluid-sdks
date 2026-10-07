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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class CreateDagsterCrdRequestBody {
    @JsonProperty("code_location_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> codeLocationImage = JsonField.missing();

    @JsonProperty("compute_log_bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> computeLogBucket = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_tier")
    private NodeTier nodeTier;

    @JsonProperty("postgres_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> postgresRef = JsonField.missing();

    @JsonProperty("sleep_mode")
    private Boolean sleepMode;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("webserver_replicas")
    private Integer webserverReplicas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateDagsterCrdRequestBody() {}

    private CreateDagsterCrdRequestBody(Builder builder) {
        this.codeLocationImage = builder.codeLocationImage;
        this.computeLogBucket = builder.computeLogBucket;
        this.description = builder.description;
        this.name = builder.name;
        this.nodeTier = builder.nodeTier;
        this.postgresRef = builder.postgresRef;
        this.sleepMode = builder.sleepMode;
        this.tags = Utils.copyList(builder.tags);
        this.webserverReplicas = builder.webserverReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateDagsterCrdRequestBody}.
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
        builder.codeLocationImage = codeLocationImage;
        builder.computeLogBucket = computeLogBucket;
        builder.description = description;
        builder.name = name;
        builder.nodeTier = nodeTier;
        builder.postgresRef = postgresRef;
        builder.sleepMode = sleepMode;
        builder.tags = Utils.mutableList(tags);
        builder.webserverReplicas = webserverReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Image of the user-code (code location) gRPC server. When omitted, the operator-default image
     * is used.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> codeLocationImage() {
        return codeLocationImage.asOptional();
    }

    /**
     * Name of an existing object-storage bucket for Dagster compute logs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> computeLogBucket() {
        return computeLogBucket.asOptional();
    }

    /**
     * Optional description (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset
     */
    public Optional<NodeTier> nodeTier() {
        return Optional.ofNullable(nodeTier);
    }

    /**
     * Name of an existing <code>ManagedPostgreSQL</code> (in the Harbor namespace) to host
     * Dagster's run/event/schedule storage. When omitted, the operator provisions a dedicated
     * <code>ManagedPostgreSQL</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> postgresRef() {
        return postgresRef.asOptional();
    }

    /**
     * Sleep mode: scale webserver + daemon to 0 (schedules stop firing).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> sleepMode() {
        return Optional.ofNullable(sleepMode);
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * Number of Dagster webserver replicas (0-10).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> webserverReplicas() {
        return Optional.ofNullable(webserverReplicas);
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
        CreateDagsterCrdRequestBody that = (CreateDagsterCrdRequestBody) o;
        return Objects.equals(codeLocationImage, that.codeLocationImage)
                && Objects.equals(computeLogBucket, that.computeLogBucket)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(postgresRef, that.postgresRef)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(tags, that.tags)
                && Objects.equals(webserverReplicas, that.webserverReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                codeLocationImage,
                computeLogBucket,
                description,
                name,
                nodeTier,
                postgresRef,
                sleepMode,
                tags,
                webserverReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateDagsterCrdRequestBody{"
                + "codeLocationImage="
                + codeLocationImage
                + ", computeLogBucket="
                + computeLogBucket
                + ", description="
                + description
                + ", name="
                + name
                + ", nodeTier="
                + nodeTier
                + ", postgresRef="
                + postgresRef
                + ", sleepMode="
                + sleepMode
                + ", tags="
                + tags
                + ", webserverReplicas="
                + webserverReplicas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateDagsterCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> codeLocationImage = JsonField.missing();
        private JsonField<String> computeLogBucket = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private String name;
        private NodeTier nodeTier;
        private JsonField<String> postgresRef = JsonField.missing();
        private Boolean sleepMode;
        private List<String> tags;
        private Integer webserverReplicas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Image of the user-code (code location) gRPC server. When omitted, the operator-default
         * image is used.
         *
         * @param codeLocationImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeLocationImage(String codeLocationImage) {
            this.codeLocationImage = JsonField.ofNullable(codeLocationImage);
            return this;
        }

        /**
         * Name of an existing object-storage bucket for Dagster compute logs.
         *
         * @param computeLogBucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder computeLogBucket(String computeLogBucket) {
            this.computeLogBucket = JsonField.ofNullable(computeLogBucket);
            return this;
        }

        /**
         * Optional description (DB-only, not stored in the CRD).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code node_tier} property.
         *
         * @param nodeTier the value
         * @return this builder
         */
        public Builder nodeTier(NodeTier nodeTier) {
            this.nodeTier = nodeTier;
            return this;
        }

        /**
         * Name of an existing <code>ManagedPostgreSQL</code> (in the Harbor namespace) to host
         * Dagster's run/event/schedule storage. When omitted, the operator provisions a dedicated
         * <code>ManagedPostgreSQL</code>.
         *
         * @param postgresRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder postgresRef(String postgresRef) {
            this.postgresRef = JsonField.ofNullable(postgresRef);
            return this;
        }

        /**
         * Sleep mode: scale webserver + daemon to 0 (schedules stop firing).
         *
         * @param sleepMode the value
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = sleepMode;
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in the CRD).
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Number of Dagster webserver replicas (0-10).
         *
         * @param webserverReplicas the value
         * @return this builder
         */
        public Builder webserverReplicas(Integer webserverReplicas) {
            this.webserverReplicas = webserverReplicas;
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
         * The {@code CreateDagsterCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateDagsterCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            return new CreateDagsterCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateDagsterCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateDagsterCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateDagsterCrdRequestBody.class);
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
