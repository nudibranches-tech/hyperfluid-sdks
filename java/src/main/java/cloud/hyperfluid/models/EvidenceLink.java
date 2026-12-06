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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where the UI sends the user to see what a step saw. Filled by the server from the step's stored
 * target: the model never writes a URL.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EvidenceLink {
    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> from = JsonField.missing();

    @JsonProperty("kind")
    private EvidenceLinkKind kind;

    @JsonProperty("pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pod = JsonField.missing();

    @JsonProperty("resource")
    private ResourceRef resource;

    @JsonProperty("search")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> search = JsonField.missing();

    @JsonProperty("to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> to = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EvidenceLink() {}

    private EvidenceLink(Builder builder) {
        this.from = builder.from;
        this.kind = builder.kind;
        this.pod = builder.pod;
        this.resource = builder.resource;
        this.search = builder.search;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EvidenceLink}.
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
        builder.from = from;
        builder.kind = kind;
        builder.pod = pod;
        builder.resource = resource;
        builder.search = search;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> from() {
        return from.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public EvidenceLinkKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code pod} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pod() {
        return pod.asOptional();
    }

    /**
     * The {@code resource} property.
     *
     * @return the value, never null
     */
    public ResourceRef resource() {
        return Utils.required(resource, "resource");
    }

    /**
     * The {@code search} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> search() {
        return search.asOptional();
    }

    /**
     * The {@code to} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> to() {
        return to.asOptional();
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
        EvidenceLink that = (EvidenceLink) o;
        return Objects.equals(from, that.from)
                && Objects.equals(kind, that.kind)
                && Objects.equals(pod, that.pod)
                && Objects.equals(resource, that.resource)
                && Objects.equals(search, that.search)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, kind, pod, resource, search, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "EvidenceLink{"
                + "from="
                + from
                + ", kind="
                + kind
                + ", pod="
                + pod
                + ", resource="
                + resource
                + ", search="
                + search
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EvidenceLink}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> from = JsonField.missing();
        private EvidenceLinkKind kind;
        private JsonField<String> pod = JsonField.missing();
        private ResourceRef resource;
        private JsonField<String> search = JsonField.missing();
        private JsonField<OffsetDateTime> to = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from} property.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(EvidenceLinkKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code pod} property.
         *
         * @param pod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pod(String pod) {
            this.pod = JsonField.ofNullable(pod);
            return this;
        }

        /**
         * The {@code resource} property.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The {@code search} property.
         *
         * @param search the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder search(String search) {
            this.search = JsonField.ofNullable(search);
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = JsonField.ofNullable(to);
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
         * The {@code EvidenceLink}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EvidenceLink build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(resource, "resource");
            return new EvidenceLink(this);
        }
    }

    /**
     * Parse {@code json} as {@code EvidenceLink}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EvidenceLink fromJson(String json) {
        return Utils.parse(json, EvidenceLink.class);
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
