// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * Audit payload for a preview session opened while the organization is in audit mode with <code>
 * PreviewPosture::Record</code>.
 *
 * <p>The preview forwards arbitrary HTTP and WebSocket traffic to a port the user chose, so its
 * contents are outside every tap this feature installs. What is recordable, and what a reviewer
 * needs, is that the channel was opened at all.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationPreviewSessionLog {
    @JsonProperty("port")
    private Integer port;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("ttl_seconds")
    private Long ttlSeconds;

    @JsonProperty("workstation_id")
    private UUID workstationId;

    @JsonProperty("workstation_name")
    private String workstationName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationPreviewSessionLog() {}

    private WorkstationPreviewSessionLog(Builder builder) {
        this.port = builder.port;
        this.resourceId = builder.resourceId;
        this.ttlSeconds = builder.ttlSeconds;
        this.workstationId = builder.workstationId;
        this.workstationName = builder.workstationName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationPreviewSessionLog}.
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
        builder.port = port;
        builder.resourceId = resourceId;
        builder.ttlSeconds = ttlSeconds;
        builder.workstationId = workstationId;
        builder.workstationName = workstationName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Port the preview was authorized for.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * See [<code>WorkstationAgentRequestLog::resource_id</code>].
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * Lifetime of the capability minted, in seconds. The preview cookie is the capability and the
     * proxy re-runs no live check, so this is how long the unrecorded channel stayed open at most.
     *
     * @return the value, never null
     */
    public Long ttlSeconds() {
        return Utils.required(ttlSeconds, "ttl_seconds");
    }

    /**
     * The {@code workstation_id} property.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
    }

    /**
     * The {@code workstation_name} property.
     *
     * @return the value, never null
     */
    public String workstationName() {
        return Utils.required(workstationName, "workstation_name");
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
        WorkstationPreviewSessionLog that = (WorkstationPreviewSessionLog) o;
        return Objects.equals(port, that.port)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(ttlSeconds, that.ttlSeconds)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(workstationName, that.workstationName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                port, resourceId, ttlSeconds, workstationId, workstationName, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationPreviewSessionLog{"
                + "port="
                + port
                + ", resourceId="
                + resourceId
                + ", ttlSeconds="
                + ttlSeconds
                + ", workstationId="
                + workstationId
                + ", workstationName="
                + workstationName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationPreviewSessionLog}. */
    public static final class Builder {
        private Integer port;
        private String resourceId;
        private Long ttlSeconds;
        private UUID workstationId;
        private String workstationName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Port the preview was authorized for.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * See [<code>WorkstationAgentRequestLog::resource_id</code>].
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * Lifetime of the capability minted, in seconds. The preview cookie is the capability and
         * the proxy re-runs no live check, so this is how long the unrecorded channel stayed open
         * at most.
         *
         * @param ttlSeconds the value
         * @return this builder
         */
        public Builder ttlSeconds(Long ttlSeconds) {
            this.ttlSeconds = ttlSeconds;
            return this;
        }

        /**
         * The {@code workstation_id} property.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
            return this;
        }

        /**
         * The {@code workstation_name} property.
         *
         * @param workstationName the value
         * @return this builder
         */
        public Builder workstationName(String workstationName) {
            this.workstationName = workstationName;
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
         * The {@code WorkstationPreviewSessionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationPreviewSessionLog build() {
            Utils.checkRequired(port, "port");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(ttlSeconds, "ttl_seconds");
            Utils.checkRequired(workstationId, "workstation_id");
            Utils.checkRequired(workstationName, "workstation_name");
            return new WorkstationPreviewSessionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationPreviewSessionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationPreviewSessionLog fromJson(String json) {
        return Utils.parse(json, WorkstationPreviewSessionLog.class);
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
