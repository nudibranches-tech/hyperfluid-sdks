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
public final class DeletePreviewResponse {
    @JsonProperty("crd_present")
    private Boolean crdPresent;

    @JsonProperty("downstream")
    private List<DeletePreviewDownstream> downstream;

    @JsonProperty("fqn")
    private String fqn;

    @JsonProperty("owner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CrdOwner> owner = JsonField.missing();

    @JsonProperty("short_name")
    private String shortName;

    @JsonProperty("warnings")
    private List<DeleteWarning> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeletePreviewResponse() {}

    private DeletePreviewResponse(Builder builder) {
        this.crdPresent = builder.crdPresent;
        this.downstream = Utils.copyList(builder.downstream);
        this.fqn = builder.fqn;
        this.owner = builder.owner;
        this.shortName = builder.shortName;
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeletePreviewResponse}.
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
        builder.crdPresent = crdPresent;
        builder.downstream = Utils.mutableList(downstream);
        builder.fqn = fqn;
        builder.owner = owner;
        builder.shortName = shortName;
        builder.warnings = Utils.mutableList(warnings);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>true</code> when the table or schema is declared on the platform. If <code>false</code>
     * , the delete goes straight to Trino and nothing else is removed with it.
     *
     * @return the value, never null
     */
    public Boolean crdPresent() {
        return Utils.required(crdPresent, "crd_present");
    }

    /**
     * Resources that will also be affected. Empty for table deletes today; populated for schema
     * deletes with child-table count.
     *
     * @return the value, never null
     */
    public List<DeletePreviewDownstream> downstream() {
        return Utils.required(downstream, "downstream");
    }

    /**
     * Fully-qualified name of the target (<code>catalog.schema</code> or <code>catalog.schema.table
     * </code>).
     *
     * @return the value, never null
     */
    public String fqn() {
        return Utils.required(fqn, "fqn");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CrdOwner> owner() {
        return owner.asOptional();
    }

    /**
     * Canonical unqualified name the user types in the confirm box. Emitted by the server (instead
     * of letting the client <code>split(".")</code> the <code>fqn</code>) so identifiers with
     * embedded dots — Trino allows <code>"schema.with.dots"</code> when quoted — don't round-trip
     * to a garbled token the user can't physically type.
     *
     * @return the value, never null
     */
    public String shortName() {
        return Utils.required(shortName, "short_name");
    }

    /**
     * Pre-rendered, user-facing warnings. The UI can render them directly; severity controls the
     * color.
     *
     * @return the value, never null
     */
    public List<DeleteWarning> warnings() {
        return Utils.required(warnings, "warnings");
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
        DeletePreviewResponse that = (DeletePreviewResponse) o;
        return Objects.equals(crdPresent, that.crdPresent)
                && Objects.equals(downstream, that.downstream)
                && Objects.equals(fqn, that.fqn)
                && Objects.equals(owner, that.owner)
                && Objects.equals(shortName, that.shortName)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                crdPresent, downstream, fqn, owner, shortName, warnings, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeletePreviewResponse{"
                + "crdPresent="
                + crdPresent
                + ", downstream="
                + downstream
                + ", fqn="
                + fqn
                + ", owner="
                + owner
                + ", shortName="
                + shortName
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeletePreviewResponse}. */
    public static final class Builder {
        private Boolean crdPresent;
        private List<DeletePreviewDownstream> downstream;
        private String fqn;
        private JsonField<CrdOwner> owner = JsonField.missing();
        private String shortName;
        private List<DeleteWarning> warnings;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>true</code> when the table or schema is declared on the platform. If <code>false
         * </code>, the delete goes straight to Trino and nothing else is removed with it.
         *
         * @param crdPresent the value
         * @return this builder
         */
        public Builder crdPresent(Boolean crdPresent) {
            this.crdPresent = crdPresent;
            return this;
        }

        /**
         * Resources that will also be affected. Empty for table deletes today; populated for schema
         * deletes with child-table count.
         *
         * @param downstream the value
         * @return this builder
         */
        public Builder downstream(List<DeletePreviewDownstream> downstream) {
            this.downstream = Utils.mutableList(downstream);
            return this;
        }

        /**
         * Adds an item to {@code downstream}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDownstreamItem(DeletePreviewDownstream item) {
            if (this.downstream == null) {
                this.downstream = new ArrayList<>();
            }
            this.downstream.add(item);
            return this;
        }

        /**
         * Fully-qualified name of the target (<code>catalog.schema</code> or <code>
         * catalog.schema.table</code>).
         *
         * @param fqn the value
         * @return this builder
         */
        public Builder fqn(String fqn) {
            this.fqn = fqn;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder owner(CrdOwner owner) {
            this.owner = JsonField.ofNullable(owner);
            return this;
        }

        /**
         * Canonical unqualified name the user types in the confirm box. Emitted by the server
         * (instead of letting the client <code>split(".")</code> the <code>fqn</code>) so
         * identifiers with embedded dots — Trino allows <code>"schema.with.dots"</code> when quoted
         * — don't round-trip to a garbled token the user can't physically type.
         *
         * @param shortName the value
         * @return this builder
         */
        public Builder shortName(String shortName) {
            this.shortName = shortName;
            return this;
        }

        /**
         * Pre-rendered, user-facing warnings. The UI can render them directly; severity controls
         * the color.
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<DeleteWarning> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(DeleteWarning item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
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
         * The {@code DeletePreviewResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeletePreviewResponse build() {
            Utils.checkRequired(crdPresent, "crd_present");
            Utils.checkRequired(downstream, "downstream");
            Utils.checkRequired(fqn, "fqn");
            Utils.checkRequired(shortName, "short_name");
            Utils.checkRequired(warnings, "warnings");
            return new DeletePreviewResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeletePreviewResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeletePreviewResponse fromJson(String json) {
        return Utils.parse(json, DeletePreviewResponse.class);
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
