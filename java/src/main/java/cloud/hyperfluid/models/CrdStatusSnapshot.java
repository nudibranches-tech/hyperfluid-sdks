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
 * Projection of a Hyperfluid CRD's <code>.status</code> subresource, suitable for surfacing in list
 * endpoints so the UI can render a live status badge without having to call kube-apiserver itself.
 *
 * <p>- For <code>TrinoSchema</code>: <code>phase</code> + <code>message</code> are populated; drift
 * fields stay empty. - For <code>TrinoTable</code>: all four fields are meaningful — <code>
 * missing_columns</code> and <code>extra_columns</code> come from the reconciler's drift detection.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CrdStatusSnapshot {
    @JsonProperty("extraColumns")
    private List<String> extraColumns;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("missingColumns")
    private List<String> missingColumns;

    @JsonProperty("phase")
    private String phase;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CrdStatusSnapshot() {}

    private CrdStatusSnapshot(Builder builder) {
        this.extraColumns = Utils.copyList(builder.extraColumns);
        this.message = builder.message;
        this.missingColumns = Utils.copyList(builder.missingColumns);
        this.phase = builder.phase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CrdStatusSnapshot}.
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
        builder.extraColumns = Utils.mutableList(extraColumns);
        builder.message = message;
        builder.missingColumns = Utils.mutableList(missingColumns);
        builder.phase = phase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Columns present in Trino but not declared in the CRD spec. The reconciler never drops these
     * automatically. Empty for schemas.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extraColumns() {
        return Optional.ofNullable(extraColumns);
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Columns declared in the CRD spec but absent from the actual Trino table (subject to opt-in
     * migration). Empty for schemas.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> missingColumns() {
        return Optional.ofNullable(missingColumns);
    }

    /**
     * <code>Pending</code> / <code>Ready</code> / <code>Drifted</code> / <code>Failed</code> /
     * <code>Terminating</code>. Stringly-typed because <code>TrinoSchema</code> and <code>
     * TrinoTable</code> don't share the same phase enum (Drifted is Table-only).
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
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
        CrdStatusSnapshot that = (CrdStatusSnapshot) o;
        return Objects.equals(extraColumns, that.extraColumns)
                && Objects.equals(message, that.message)
                && Objects.equals(missingColumns, that.missingColumns)
                && Objects.equals(phase, that.phase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extraColumns, message, missingColumns, phase, additionalProperties);
    }

    @Override
    public String toString() {
        return "CrdStatusSnapshot{"
                + "extraColumns="
                + extraColumns
                + ", message="
                + message
                + ", missingColumns="
                + missingColumns
                + ", phase="
                + phase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CrdStatusSnapshot}. */
    public static final class Builder {
        private List<String> extraColumns;
        private JsonField<String> message = JsonField.missing();
        private List<String> missingColumns;
        private String phase;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Columns present in Trino but not declared in the CRD spec. The reconciler never drops
         * these automatically. Empty for schemas.
         *
         * @param extraColumns the value
         * @return this builder
         */
        public Builder extraColumns(List<String> extraColumns) {
            this.extraColumns = Utils.mutableList(extraColumns);
            return this;
        }

        /**
         * Adds an item to {@code extraColumns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraColumnsItem(String item) {
            if (this.extraColumns == null) {
                this.extraColumns = new ArrayList<>();
            }
            this.extraColumns.add(item);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Columns declared in the CRD spec but absent from the actual Trino table (subject to
         * opt-in migration). Empty for schemas.
         *
         * @param missingColumns the value
         * @return this builder
         */
        public Builder missingColumns(List<String> missingColumns) {
            this.missingColumns = Utils.mutableList(missingColumns);
            return this;
        }

        /**
         * Adds an item to {@code missingColumns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingColumnsItem(String item) {
            if (this.missingColumns == null) {
                this.missingColumns = new ArrayList<>();
            }
            this.missingColumns.add(item);
            return this;
        }

        /**
         * <code>Pending</code> / <code>Ready</code> / <code>Drifted</code> / <code>Failed</code> /
         * <code>Terminating</code>. Stringly-typed because <code>TrinoSchema</code> and <code>
         * TrinoTable</code> don't share the same phase enum (Drifted is Table-only).
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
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
         * The {@code CrdStatusSnapshot}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CrdStatusSnapshot build() {
            Utils.checkRequired(phase, "phase");
            return new CrdStatusSnapshot(this);
        }
    }

    /**
     * Parse {@code json} as {@code CrdStatusSnapshot}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CrdStatusSnapshot fromJson(String json) {
        return Utils.parse(json, CrdStatusSnapshot.class);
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
