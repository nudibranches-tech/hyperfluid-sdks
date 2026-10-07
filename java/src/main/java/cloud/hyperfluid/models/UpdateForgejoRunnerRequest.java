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
 * Partial update of a <code>ForgejoRunner</code> CR. Every field is optional; an absent field
 * leaves the current value untouched.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateForgejoRunnerRequest {
    @JsonProperty("allowlists")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowlists = JsonField.missing();

    @JsonProperty("extra_egress_fqdns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> extraEgressFqdns = JsonField.missing();

    @JsonProperty("flavor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunnerFlavorDto> flavor = JsonField.missing();

    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> labels = JsonField.missing();

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("runner_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerImage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateForgejoRunnerRequest() {}

    private UpdateForgejoRunnerRequest(Builder builder) {
        this.allowlists = builder.allowlists.map(Utils::copyList);
        this.extraEgressFqdns = builder.extraEgressFqdns.map(Utils::copyList);
        this.flavor = builder.flavor;
        this.labels = builder.labels.map(Utils::copyList);
        this.replicas = builder.replicas;
        this.runnerImage = builder.runnerImage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateForgejoRunnerRequest}.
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
        builder.allowlists = allowlists.map(Utils::mutableList);
        builder.extraEgressFqdns = extraEgressFqdns.map(Utils::mutableList);
        builder.flavor = flavor;
        builder.labels = labels.map(Utils::mutableList);
        builder.replicas = replicas;
        builder.runnerImage = runnerImage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replacement allow-list references. An empty list detaches them all.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowlists() {
        return allowlists.asOptional();
    }

    /**
     * Replacement extra egress FQDNs. The platform registry host the console injected at creation
     * is always kept, so an empty list leaves only that.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> extraEgressFqdns() {
        return extraEgressFqdns.asOptional();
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
     * Replacement registration labels. An empty list clears them (the runner then only accepts jobs
     * without a label constraint).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> labels() {
        return labels.asOptional();
    }

    /**
     * New replica count; must be at least 1.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * Replacement runner image. An empty string returns the runner to the platform default, which
     * is resolved at reconcile time.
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
        UpdateForgejoRunnerRequest that = (UpdateForgejoRunnerRequest) o;
        return Objects.equals(allowlists, that.allowlists)
                && Objects.equals(extraEgressFqdns, that.extraEgressFqdns)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(labels, that.labels)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(runnerImage, that.runnerImage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowlists,
                extraEgressFqdns,
                flavor,
                labels,
                replicas,
                runnerImage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateForgejoRunnerRequest{"
                + "allowlists="
                + allowlists
                + ", extraEgressFqdns="
                + extraEgressFqdns
                + ", flavor="
                + flavor
                + ", labels="
                + labels
                + ", replicas="
                + replicas
                + ", runnerImage="
                + runnerImage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateForgejoRunnerRequest}. */
    public static final class Builder {
        private JsonField<List<String>> allowlists = JsonField.missing();
        private JsonField<List<String>> extraEgressFqdns = JsonField.missing();
        private JsonField<RunnerFlavorDto> flavor = JsonField.missing();
        private JsonField<List<String>> labels = JsonField.missing();
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<String> runnerImage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replacement allow-list references. An empty list detaches them all.
         *
         * @param allowlists the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = JsonField.ofNullable(Utils.mutableList(allowlists));
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            List<String> items = this.allowlists.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.allowlists = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Replacement extra egress FQDNs. The platform registry host the console injected at
         * creation is always kept, so an empty list leaves only that.
         *
         * @param extraEgressFqdns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraEgressFqdns(List<String> extraEgressFqdns) {
            this.extraEgressFqdns = JsonField.ofNullable(Utils.mutableList(extraEgressFqdns));
            return this;
        }

        /**
         * Adds an item to {@code extra_egress_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraEgressFqdnsItem(String item) {
            List<String> items = this.extraEgressFqdns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.extraEgressFqdns = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * Replacement registration labels. An empty list clears them (the runner then only accepts
         * jobs without a label constraint).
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
         * New replica count; must be at least 1.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * Replacement runner image. An empty string returns the runner to the platform default,
         * which is resolved at reconcile time.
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
         * The {@code UpdateForgejoRunnerRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateForgejoRunnerRequest build() {
            return new UpdateForgejoRunnerRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateForgejoRunnerRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateForgejoRunnerRequest fromJson(String json) {
        return Utils.parse(json, UpdateForgejoRunnerRequest.class);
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
