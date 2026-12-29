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

/**
 * Request body for creating a Forgejo runner.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateForgejoRunnerRequest {
    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("flavor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunnerFlavorDto> flavor = JsonField.missing();

    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> labels = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("runner_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerImage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateForgejoRunnerRequest() {}

    private CreateForgejoRunnerRequest(Builder builder) {
        this.egress = builder.egress;
        this.flavor = builder.flavor;
        this.labels = builder.labels.map(Utils::copyList);
        this.name = builder.name;
        this.replicas = builder.replicas;
        this.runnerImage = builder.runnerImage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateForgejoRunnerRequest}.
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
        builder.egress = egress;
        builder.flavor = flavor;
        builder.labels = labels.map(Utils::mutableList);
        builder.name = name;
        builder.replicas = replicas;
        builder.runnerImage = runnerImage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code flavor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunnerFlavorDto> flavor() {
        return flavor.asOptional();
    }

    /**
     * Forgejo runner labels assigned during registration (e.g. <code>["ubuntu-latest", "docker"]
     * </code>). Determines which <code>runs-on:</code> tags the runner accepts.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> labels() {
        return labels.asOptional();
    }

    /**
     * Runner name, a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only, 1–63
     * chars, cannot start or end with a hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Number of runner pod replicas. Defaults to 1.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * Runner container image. Defaults to the pinned Forgejo runner release. Override to pin a
     * different tag or use a custom image compatible with the Forgejo runner binary CLI.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerImage() {
        return runnerImage.asOptional();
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
        CreateForgejoRunnerRequest that = (CreateForgejoRunnerRequest) o;
        return Objects.equals(egress, that.egress)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(labels, that.labels)
                && Objects.equals(name, that.name)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(runnerImage, that.runnerImage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                egress, flavor, labels, name, replicas, runnerImage, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateForgejoRunnerRequest{"
                + "egress="
                + egress
                + ", flavor="
                + flavor
                + ", labels="
                + labels
                + ", name="
                + name
                + ", replicas="
                + replicas
                + ", runnerImage="
                + runnerImage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateForgejoRunnerRequest}. */
    public static final class Builder {
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<RunnerFlavorDto> flavor = JsonField.missing();
        private JsonField<List<String>> labels = JsonField.missing();
        private String name;
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<String> runnerImage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code flavor} property.
         *
         * @param flavor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder flavor(RunnerFlavorDto flavor) {
            this.flavor = JsonField.ofNullable(flavor);
            return this;
        }

        /**
         * Forgejo runner labels assigned during registration (e.g. <code>
         * ["ubuntu-latest", "docker"]</code>). Determines which <code>runs-on:</code> tags the
         * runner accepts.
         *
         * @param labels the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder labels(List<String> labels) {
            this.labels = JsonField.ofNullable(Utils.mutableList(labels));
            return this;
        }

        /**
         * Adds an item to {@code labels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLabelsItem(String item) {
            List<String> items = this.labels.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.labels = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Runner name, a valid DNS-1123 label: lowercase alphanumeric characters and hyphens only,
         * 1–63 chars, cannot start or end with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Number of runner pod replicas. Defaults to 1.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * Runner container image. Defaults to the pinned Forgejo runner release. Override to pin a
         * different tag or use a custom image compatible with the Forgejo runner binary CLI.
         *
         * @param runnerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerImage(String runnerImage) {
            this.runnerImage = JsonField.ofNullable(runnerImage);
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
         * The {@code CreateForgejoRunnerRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateForgejoRunnerRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateForgejoRunnerRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateForgejoRunnerRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateForgejoRunnerRequest fromJson(String json) {
        return Utils.parse(json, CreateForgejoRunnerRequest.class);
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
