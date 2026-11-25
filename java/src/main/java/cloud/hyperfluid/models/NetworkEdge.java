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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NetworkEdge {
    @JsonProperty("cut")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EdgeCut> cut = JsonField.missing();

    @JsonProperty("cuttable")
    private Boolean cuttable;

    @JsonProperty("declared_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DeclaredBy> declaredBy = JsonField.missing();

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("direction")
    private NetworkDirection direction;

    @JsonProperty("entry_point")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entryPoint = JsonField.missing();

    @JsonProperty("first_seen")
    private OffsetDateTime firstSeen;

    @JsonProperty("flow_count")
    private Long flowCount;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_seen")
    private OffsetDateTime lastSeen;

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("protocol")
    private NetworkProtocol protocol;

    @JsonProperty("source")
    private String source;

    @JsonProperty("verdict")
    private NetworkVerdict verdict;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NetworkEdge() {}

    private NetworkEdge(Builder builder) {
        this.cut = builder.cut;
        this.cuttable = builder.cuttable;
        this.declaredBy = builder.declaredBy;
        this.destination = builder.destination;
        this.direction = builder.direction;
        this.entryPoint = builder.entryPoint;
        this.firstSeen = builder.firstSeen;
        this.flowCount = builder.flowCount;
        this.id = builder.id;
        this.lastSeen = builder.lastSeen;
        this.port = builder.port;
        this.protocol = builder.protocol;
        this.source = builder.source;
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NetworkEdge}.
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
        builder.cut = cut;
        builder.cuttable = cuttable;
        builder.declaredBy = declaredBy;
        builder.destination = destination;
        builder.direction = direction;
        builder.entryPoint = entryPoint;
        builder.firstSeen = firstSeen;
        builder.flowCount = flowCount;
        builder.id = id;
        builder.lastSeen = lastSeen;
        builder.port = port;
        builder.protocol = protocol;
        builder.source = source;
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cut} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EdgeCut> cut() {
        return cut.asOptional();
    }

    /**
     * The edge can be cut: a declaration allows it and nothing cuts it yet. Whether the caller may
     * do it is decided when they try.
     *
     * @return the value, never null
     */
    public Boolean cuttable() {
        return Utils.required(cuttable, "cuttable");
    }

    /**
     * The {@code declared_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DeclaredBy> declaredBy() {
        return declaredBy.asOptional();
    }

    /**
     * A [<code>NetworkNode::id</code>].
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code direction} property.
     *
     * @return the value, never null
     */
    public NetworkDirection direction() {
        return Utils.required(direction, "direction");
    }

    /**
     * For traffic entering a resource that has a public endpoint: the hostname or address it is
     * reached at from outside.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entryPoint() {
        return entryPoint.asOptional();
    }

    /**
     * The {@code first_seen} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSeen() {
        return Utils.required(firstSeen, "first_seen");
    }

    /**
     * Flow events folded into this edge since it was first seen.
     *
     * @return the value, never null
     */
    public Long flowCount() {
        return Utils.required(flowCount, "flow_count");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code last_seen} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSeen() {
        return Utils.required(lastSeen, "last_seen");
    }

    /**
     * The destination port; <code>None</code> for ICMP.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public NetworkProtocol protocol() {
        return Utils.required(protocol, "protocol");
    }

    /**
     * A [<code>NetworkNode::id</code>].
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code verdict} property.
     *
     * @return the value, never null
     */
    public NetworkVerdict verdict() {
        return Utils.required(verdict, "verdict");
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
        NetworkEdge that = (NetworkEdge) o;
        return Objects.equals(cut, that.cut)
                && Objects.equals(cuttable, that.cuttable)
                && Objects.equals(declaredBy, that.declaredBy)
                && Objects.equals(destination, that.destination)
                && Objects.equals(direction, that.direction)
                && Objects.equals(entryPoint, that.entryPoint)
                && Objects.equals(firstSeen, that.firstSeen)
                && Objects.equals(flowCount, that.flowCount)
                && Objects.equals(id, that.id)
                && Objects.equals(lastSeen, that.lastSeen)
                && Objects.equals(port, that.port)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(source, that.source)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cut,
                cuttable,
                declaredBy,
                destination,
                direction,
                entryPoint,
                firstSeen,
                flowCount,
                id,
                lastSeen,
                port,
                protocol,
                source,
                verdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NetworkEdge{"
                + "cut="
                + cut
                + ", cuttable="
                + cuttable
                + ", declaredBy="
                + declaredBy
                + ", destination="
                + destination
                + ", direction="
                + direction
                + ", entryPoint="
                + entryPoint
                + ", firstSeen="
                + firstSeen
                + ", flowCount="
                + flowCount
                + ", id="
                + id
                + ", lastSeen="
                + lastSeen
                + ", port="
                + port
                + ", protocol="
                + protocol
                + ", source="
                + source
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NetworkEdge}. */
    public static final class Builder {
        private JsonField<EdgeCut> cut = JsonField.missing();
        private Boolean cuttable;
        private JsonField<DeclaredBy> declaredBy = JsonField.missing();
        private String destination;
        private NetworkDirection direction;
        private JsonField<String> entryPoint = JsonField.missing();
        private OffsetDateTime firstSeen;
        private Long flowCount;
        private UUID id;
        private OffsetDateTime lastSeen;
        private JsonField<Integer> port = JsonField.missing();
        private NetworkProtocol protocol;
        private String source;
        private NetworkVerdict verdict;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cut} property.
         *
         * @param cut the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cut(EdgeCut cut) {
            this.cut = JsonField.ofNullable(cut);
            return this;
        }

        /**
         * The edge can be cut: a declaration allows it and nothing cuts it yet. Whether the caller
         * may do it is decided when they try.
         *
         * @param cuttable the value
         * @return this builder
         */
        public Builder cuttable(Boolean cuttable) {
            this.cuttable = cuttable;
            return this;
        }

        /**
         * The {@code declared_by} property.
         *
         * @param declaredBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder declaredBy(DeclaredBy declaredBy) {
            this.declaredBy = JsonField.ofNullable(declaredBy);
            return this;
        }

        /**
         * A [<code>NetworkNode::id</code>].
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code direction} property.
         *
         * @param direction the value
         * @return this builder
         */
        public Builder direction(NetworkDirection direction) {
            this.direction = direction;
            return this;
        }

        /**
         * For traffic entering a resource that has a public endpoint: the hostname or address it is
         * reached at from outside.
         *
         * @param entryPoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entryPoint(String entryPoint) {
            this.entryPoint = JsonField.ofNullable(entryPoint);
            return this;
        }

        /**
         * The {@code first_seen} property.
         *
         * @param firstSeen the value
         * @return this builder
         */
        public Builder firstSeen(OffsetDateTime firstSeen) {
            this.firstSeen = firstSeen;
            return this;
        }

        /**
         * Flow events folded into this edge since it was first seen.
         *
         * @param flowCount the value
         * @return this builder
         */
        public Builder flowCount(Long flowCount) {
            this.flowCount = flowCount;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code last_seen} property.
         *
         * @param lastSeen the value
         * @return this builder
         */
        public Builder lastSeen(OffsetDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        /**
         * The destination port; <code>None</code> for ICMP.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(NetworkProtocol protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * A [<code>NetworkNode::id</code>].
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code verdict} property.
         *
         * @param verdict the value
         * @return this builder
         */
        public Builder verdict(NetworkVerdict verdict) {
            this.verdict = verdict;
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
         * The {@code NetworkEdge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NetworkEdge build() {
            Utils.checkRequired(cuttable, "cuttable");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(direction, "direction");
            Utils.checkRequired(firstSeen, "first_seen");
            Utils.checkRequired(flowCount, "flow_count");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastSeen, "last_seen");
            Utils.checkRequired(protocol, "protocol");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(verdict, "verdict");
            return new NetworkEdge(this);
        }
    }

    /**
     * Parse {@code json} as {@code NetworkEdge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NetworkEdge fromJson(String json) {
        return Utils.parse(json, NetworkEdge.class);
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
