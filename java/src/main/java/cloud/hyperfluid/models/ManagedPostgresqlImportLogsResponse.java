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
public final class ManagedPostgresqlImportLogsResponse {
    @JsonProperty("containers")
    private List<ManagedPostgresqlImportContainerLogs> containers;

    @JsonProperty("pod_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlImportLogsResponse() {}

    private ManagedPostgresqlImportLogsResponse(Builder builder) {
        this.containers = Utils.copyList(builder.containers);
        this.podName = builder.podName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlImportLogsResponse}.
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
        builder.containers = Utils.mutableList(containers);
        builder.podName = podName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>fetch</code> first, then <code>restore</code>.
     *
     * @return the value, never null
     */
    public List<ManagedPostgresqlImportContainerLogs> containers() {
        return Utils.required(containers, "containers");
    }

    /**
     * The import pod, absent while the Job has no pod or once it was reaped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podName() {
        return podName.asOptional();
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
        ManagedPostgresqlImportLogsResponse that = (ManagedPostgresqlImportLogsResponse) o;
        return Objects.equals(containers, that.containers)
                && Objects.equals(podName, that.podName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(containers, podName, additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportLogsResponse{"
                + "containers="
                + containers
                + ", podName="
                + podName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlImportLogsResponse}. */
    public static final class Builder {
        private List<ManagedPostgresqlImportContainerLogs> containers;
        private JsonField<String> podName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>fetch</code> first, then <code>restore</code>.
         *
         * @param containers the value
         * @return this builder
         */
        public Builder containers(List<ManagedPostgresqlImportContainerLogs> containers) {
            this.containers = Utils.mutableList(containers);
            return this;
        }

        /**
         * Adds an item to {@code containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContainersItem(ManagedPostgresqlImportContainerLogs item) {
            if (this.containers == null) {
                this.containers = new ArrayList<>();
            }
            this.containers.add(item);
            return this;
        }

        /**
         * The import pod, absent while the Job has no pod or once it was reaped.
         *
         * @param podName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podName(String podName) {
            this.podName = JsonField.ofNullable(podName);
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
         * The {@code ManagedPostgresqlImportLogsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlImportLogsResponse build() {
            Utils.checkRequired(containers, "containers");
            return new ManagedPostgresqlImportLogsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlImportLogsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlImportLogsResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlImportLogsResponse.class);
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
