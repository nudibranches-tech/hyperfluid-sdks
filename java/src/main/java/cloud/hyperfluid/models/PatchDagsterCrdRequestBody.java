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
public final class PatchDagsterCrdRequestBody {
    @JsonProperty("code_location_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> codeLocationImage = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("node_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NodeTier> nodeTier = JsonField.missing();

    @JsonProperty("sleep_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sleepMode = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("webserver_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> webserverReplicas = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchDagsterCrdRequestBody() {}

    private PatchDagsterCrdRequestBody(Builder builder) {
        this.codeLocationImage = builder.codeLocationImage;
        this.description = builder.description;
        this.nodeTier = builder.nodeTier;
        this.sleepMode = builder.sleepMode;
        this.tags = builder.tags.map(Utils::copyList);
        this.webserverReplicas = builder.webserverReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchDagsterCrdRequestBody}.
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
        builder.description = description;
        builder.nodeTier = nodeTier;
        builder.sleepMode = sleepMode;
        builder.tags = tags.map(Utils::mutableList);
        builder.webserverReplicas = webserverReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Image of the user-code (code location) gRPC server.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> codeLocationImage() {
        return codeLocationImage.asOptional();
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
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NodeTier> nodeTier() {
        return nodeTier.asOptional();
    }

    /**
     * Sleep mode: scale webserver + daemon to 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sleepMode() {
        return sleepMode.asOptional();
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
    }

    /**
     * Number of Dagster webserver replicas (0-10).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> webserverReplicas() {
        return webserverReplicas.asOptional();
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
        PatchDagsterCrdRequestBody that = (PatchDagsterCrdRequestBody) o;
        return Objects.equals(codeLocationImage, that.codeLocationImage)
                && Objects.equals(description, that.description)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(tags, that.tags)
                && Objects.equals(webserverReplicas, that.webserverReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                codeLocationImage,
                description,
                nodeTier,
                sleepMode,
                tags,
                webserverReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchDagsterCrdRequestBody{"
                + "codeLocationImage="
                + codeLocationImage
                + ", description="
                + description
                + ", nodeTier="
                + nodeTier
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

    /** Builds {@link PatchDagsterCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> codeLocationImage = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<NodeTier> nodeTier = JsonField.missing();
        private JsonField<Boolean> sleepMode = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private JsonField<Integer> webserverReplicas = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Image of the user-code (code location) gRPC server.
         *
         * @param codeLocationImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeLocationImage(String codeLocationImage) {
            this.codeLocationImage = JsonField.ofNullable(codeLocationImage);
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
         * The {@code node_tier} property.
         *
         * @param nodeTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nodeTier(NodeTier nodeTier) {
            this.nodeTier = JsonField.ofNullable(nodeTier);
            return this;
        }

        /**
         * Sleep mode: scale webserver + daemon to 0.
         *
         * @param sleepMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = JsonField.ofNullable(sleepMode);
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in the CRD).
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Number of Dagster webserver replicas (0-10).
         *
         * @param webserverReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder webserverReplicas(Integer webserverReplicas) {
            this.webserverReplicas = JsonField.ofNullable(webserverReplicas);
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
         * The {@code PatchDagsterCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchDagsterCrdRequestBody build() {
            return new PatchDagsterCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchDagsterCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchDagsterCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchDagsterCrdRequestBody.class);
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
