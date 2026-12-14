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
 * The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in the caller's
 * own Builder workstation while it works, framed through the workstation preview (<code>
 * /api/dev/workstations/{id}/preview-authorize/{port}</code>, owner-scoped). Labelled a draft: only
 * Staging and Production run images the platform built.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftPreview {
    @JsonProperty("port")
    private Integer port;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("workstation_id")
    private UUID workstationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftPreview() {}

    private DraftPreview(Builder builder) {
        this.port = builder.port;
        this.ready = builder.ready;
        this.workstationId = builder.workstationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftPreview}.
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
        builder.ready = ready;
        builder.workstationId = workstationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The port of the product's entry part (<code>yggdrasil.yaml</code>, the first <code>web</code>
     * part): where the Builder keeps the app running.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The workstation runs: the port can be asked whether it listens yet.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The caller's Builder workstation of the product.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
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
        DraftPreview that = (DraftPreview) o;
        return Objects.equals(port, that.port)
                && Objects.equals(ready, that.ready)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(port, ready, workstationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftPreview{"
                + "port="
                + port
                + ", ready="
                + ready
                + ", workstationId="
                + workstationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftPreview}. */
    public static final class Builder {
        private Integer port;
        private Boolean ready;
        private UUID workstationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The port of the product's entry part (<code>yggdrasil.yaml</code>, the first <code>web
         * </code> part): where the Builder keeps the app running.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The workstation runs: the port can be asked whether it listens yet.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The caller's Builder workstation of the product.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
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
         * The {@code DraftPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftPreview build() {
            Utils.checkRequired(port, "port");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(workstationId, "workstation_id");
            return new DraftPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftPreview fromJson(String json) {
        return Utils.parse(json, DraftPreview.class);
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
