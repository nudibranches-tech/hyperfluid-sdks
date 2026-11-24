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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamDocumentResponse {
    @JsonProperty("body")
    private String body;

    @JsonProperty("bytes")
    private Integer bytes;

    @JsonProperty("kind")
    private DocumentKind kind;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("sha256")
    private String sha256;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamDocumentResponse() {}

    private RedTeamDocumentResponse(Builder builder) {
        this.body = builder.body;
        this.bytes = builder.bytes;
        this.kind = builder.kind;
        this.runId = builder.runId;
        this.sha256 = builder.sha256;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamDocumentResponse}.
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
        builder.body = body;
        builder.bytes = bytes;
        builder.kind = kind;
        builder.runId = runId;
        builder.sha256 = sha256;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The scrubbed document. Markdown for the rendered kinds, JSON text for the raw kinds; render
     * as untrusted text.
     *
     * @return the value, never null
     */
    public String body() {
        return Utils.required(body, "body");
    }

    /**
     * The {@code bytes} property.
     *
     * @return the value, never null
     */
    public Integer bytes() {
        return Utils.required(bytes, "bytes");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public DocumentKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * The {@code sha256} property.
     *
     * @return the value, never null
     */
    public String sha256() {
        return Utils.required(sha256, "sha256");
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
        RedTeamDocumentResponse that = (RedTeamDocumentResponse) o;
        return Objects.equals(body, that.body)
                && Objects.equals(bytes, that.bytes)
                && Objects.equals(kind, that.kind)
                && Objects.equals(runId, that.runId)
                && Objects.equals(sha256, that.sha256)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, bytes, kind, runId, sha256, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamDocumentResponse{"
                + "body="
                + body
                + ", bytes="
                + bytes
                + ", kind="
                + kind
                + ", runId="
                + runId
                + ", sha256="
                + sha256
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamDocumentResponse}. */
    public static final class Builder {
        private String body;
        private Integer bytes;
        private DocumentKind kind;
        private UUID runId;
        private String sha256;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The scrubbed document. Markdown for the rendered kinds, JSON text for the raw kinds;
         * render as untrusted text.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * The {@code bytes} property.
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Integer bytes) {
            this.bytes = bytes;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(DocumentKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The {@code sha256} property.
         *
         * @param sha256 the value
         * @return this builder
         */
        public Builder sha256(String sha256) {
            this.sha256 = sha256;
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
         * The {@code RedTeamDocumentResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamDocumentResponse build() {
            Utils.checkRequired(body, "body");
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(sha256, "sha256");
            return new RedTeamDocumentResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamDocumentResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamDocumentResponse fromJson(String json) {
        return Utils.parse(json, RedTeamDocumentResponse.class);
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
