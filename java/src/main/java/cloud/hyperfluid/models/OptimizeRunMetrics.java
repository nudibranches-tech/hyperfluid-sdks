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
import java.util.Optional;

/**
 * Run-level totals across every table the run touched.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OptimizeRunMetrics {
    @JsonProperty("budget_exhausted")
    private Boolean budgetExhausted;

    @JsonProperty("bytes_after")
    private Long bytesAfter;

    @JsonProperty("bytes_before")
    private Long bytesBefore;

    @JsonProperty("files_after")
    private Long filesAfter;

    @JsonProperty("files_before")
    private Long filesBefore;

    @JsonProperty("snapshots_after")
    private Long snapshotsAfter;

    @JsonProperty("snapshots_before")
    private Long snapshotsBefore;

    @JsonProperty("tables_conflicted")
    private Integer tablesConflicted;

    @JsonProperty("tables_skipped")
    private Integer tablesSkipped;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OptimizeRunMetrics() {}

    private OptimizeRunMetrics(Builder builder) {
        this.budgetExhausted = builder.budgetExhausted;
        this.bytesAfter = builder.bytesAfter;
        this.bytesBefore = builder.bytesBefore;
        this.filesAfter = builder.filesAfter;
        this.filesBefore = builder.filesBefore;
        this.snapshotsAfter = builder.snapshotsAfter;
        this.snapshotsBefore = builder.snapshotsBefore;
        this.tablesConflicted = builder.tablesConflicted;
        this.tablesSkipped = builder.tablesSkipped;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OptimizeRunMetrics}.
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
        builder.budgetExhausted = budgetExhausted;
        builder.bytesAfter = bytesAfter;
        builder.bytesBefore = bytesBefore;
        builder.filesAfter = filesAfter;
        builder.filesBefore = filesBefore;
        builder.snapshotsAfter = snapshotsAfter;
        builder.snapshotsBefore = snapshotsBefore;
        builder.tablesConflicted = tablesConflicted;
        builder.tablesSkipped = tablesSkipped;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when the run stopped starting tables because it hit its budget.
     *
     * @return the value, never null
     */
    public Boolean budgetExhausted() {
        return Utils.required(budgetExhausted, "budget_exhausted");
    }

    /**
     * The {@code bytes_after} property.
     *
     * @return the value, never null
     */
    public Long bytesAfter() {
        return Utils.required(bytesAfter, "bytes_after");
    }

    /**
     * The {@code bytes_before} property.
     *
     * @return the value, never null
     */
    public Long bytesBefore() {
        return Utils.required(bytesBefore, "bytes_before");
    }

    /**
     * The {@code files_after} property.
     *
     * @return the value, never null
     */
    public Long filesAfter() {
        return Utils.required(filesAfter, "files_after");
    }

    /**
     * The {@code files_before} property.
     *
     * @return the value, never null
     */
    public Long filesBefore() {
        return Utils.required(filesBefore, "files_before");
    }

    /**
     * The {@code snapshots_after} property.
     *
     * @return the value, never null
     */
    public Long snapshotsAfter() {
        return Utils.required(snapshotsAfter, "snapshots_after");
    }

    /**
     * The {@code snapshots_before} property.
     *
     * @return the value, never null
     */
    public Long snapshotsBefore() {
        return Utils.required(snapshotsBefore, "snapshots_before");
    }

    /**
     * Tables the run had to leave alone because a concurrent writer kept winning the commit. Not
     * failures — the next run tries them again. <code>#[serde(default)]</code> because a runner
     * image that predates the field still reports, and a missing count has to read as "none", not
     * as a rejected report that leaves the run stuck on <code>running</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> tablesConflicted() {
        return Optional.ofNullable(tablesConflicted);
    }

    /**
     * Tables skipped because nothing changed since the last successful run.
     *
     * @return the value, never null
     */
    public Integer tablesSkipped() {
        return Utils.required(tablesSkipped, "tables_skipped");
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
        OptimizeRunMetrics that = (OptimizeRunMetrics) o;
        return Objects.equals(budgetExhausted, that.budgetExhausted)
                && Objects.equals(bytesAfter, that.bytesAfter)
                && Objects.equals(bytesBefore, that.bytesBefore)
                && Objects.equals(filesAfter, that.filesAfter)
                && Objects.equals(filesBefore, that.filesBefore)
                && Objects.equals(snapshotsAfter, that.snapshotsAfter)
                && Objects.equals(snapshotsBefore, that.snapshotsBefore)
                && Objects.equals(tablesConflicted, that.tablesConflicted)
                && Objects.equals(tablesSkipped, that.tablesSkipped)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budgetExhausted,
                bytesAfter,
                bytesBefore,
                filesAfter,
                filesBefore,
                snapshotsAfter,
                snapshotsBefore,
                tablesConflicted,
                tablesSkipped,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OptimizeRunMetrics{"
                + "budgetExhausted="
                + budgetExhausted
                + ", bytesAfter="
                + bytesAfter
                + ", bytesBefore="
                + bytesBefore
                + ", filesAfter="
                + filesAfter
                + ", filesBefore="
                + filesBefore
                + ", snapshotsAfter="
                + snapshotsAfter
                + ", snapshotsBefore="
                + snapshotsBefore
                + ", tablesConflicted="
                + tablesConflicted
                + ", tablesSkipped="
                + tablesSkipped
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OptimizeRunMetrics}. */
    public static final class Builder {
        private Boolean budgetExhausted;
        private Long bytesAfter;
        private Long bytesBefore;
        private Long filesAfter;
        private Long filesBefore;
        private Long snapshotsAfter;
        private Long snapshotsBefore;
        private Integer tablesConflicted;
        private Integer tablesSkipped;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when the run stopped starting tables because it hit its budget.
         *
         * @param budgetExhausted the value
         * @return this builder
         */
        public Builder budgetExhausted(Boolean budgetExhausted) {
            this.budgetExhausted = budgetExhausted;
            return this;
        }

        /**
         * The {@code bytes_after} property.
         *
         * @param bytesAfter the value
         * @return this builder
         */
        public Builder bytesAfter(Long bytesAfter) {
            this.bytesAfter = bytesAfter;
            return this;
        }

        /**
         * The {@code bytes_before} property.
         *
         * @param bytesBefore the value
         * @return this builder
         */
        public Builder bytesBefore(Long bytesBefore) {
            this.bytesBefore = bytesBefore;
            return this;
        }

        /**
         * The {@code files_after} property.
         *
         * @param filesAfter the value
         * @return this builder
         */
        public Builder filesAfter(Long filesAfter) {
            this.filesAfter = filesAfter;
            return this;
        }

        /**
         * The {@code files_before} property.
         *
         * @param filesBefore the value
         * @return this builder
         */
        public Builder filesBefore(Long filesBefore) {
            this.filesBefore = filesBefore;
            return this;
        }

        /**
         * The {@code snapshots_after} property.
         *
         * @param snapshotsAfter the value
         * @return this builder
         */
        public Builder snapshotsAfter(Long snapshotsAfter) {
            this.snapshotsAfter = snapshotsAfter;
            return this;
        }

        /**
         * The {@code snapshots_before} property.
         *
         * @param snapshotsBefore the value
         * @return this builder
         */
        public Builder snapshotsBefore(Long snapshotsBefore) {
            this.snapshotsBefore = snapshotsBefore;
            return this;
        }

        /**
         * Tables the run had to leave alone because a concurrent writer kept winning the commit.
         * Not failures — the next run tries them again. <code>#[serde(default)]</code> because a
         * runner image that predates the field still reports, and a missing count has to read as
         * "none", not as a rejected report that leaves the run stuck on <code>running</code>.
         *
         * @param tablesConflicted the value
         * @return this builder
         */
        public Builder tablesConflicted(Integer tablesConflicted) {
            this.tablesConflicted = tablesConflicted;
            return this;
        }

        /**
         * Tables skipped because nothing changed since the last successful run.
         *
         * @param tablesSkipped the value
         * @return this builder
         */
        public Builder tablesSkipped(Integer tablesSkipped) {
            this.tablesSkipped = tablesSkipped;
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
         * The {@code OptimizeRunMetrics}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OptimizeRunMetrics build() {
            Utils.checkRequired(budgetExhausted, "budget_exhausted");
            Utils.checkRequired(bytesAfter, "bytes_after");
            Utils.checkRequired(bytesBefore, "bytes_before");
            Utils.checkRequired(filesAfter, "files_after");
            Utils.checkRequired(filesBefore, "files_before");
            Utils.checkRequired(snapshotsAfter, "snapshots_after");
            Utils.checkRequired(snapshotsBefore, "snapshots_before");
            Utils.checkRequired(tablesSkipped, "tables_skipped");
            return new OptimizeRunMetrics(this);
        }
    }

    /**
     * Parse {@code json} as {@code OptimizeRunMetrics}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OptimizeRunMetrics fromJson(String json) {
        return Utils.parse(json, OptimizeRunMetrics.class);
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
