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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One of the variants below, told apart by {@code kind}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = ArgocdNotice.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(
            value = ArgocdNotice.AutoSyncReenabledOutside.class,
            name = "auto_sync_reenabled_outside"),
    @JsonSubTypes.Type(value = ArgocdNotice.RevisionReverted.class, name = "revision_reverted"),
    @JsonSubTypes.Type(
            value = ArgocdNotice.PausedOutsideHyperfluid.class,
            name = "paused_outside_hyperfluid"),
    @JsonSubTypes.Type(value = ArgocdNotice.SyncDeferred.class, name = "sync_deferred")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ArgocdNotice {

    private ArgocdNotice() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code auto_sync_reenabled_outside} variant.
     *
     * @return whether it is
     */
    public final boolean isAutoSyncReenabledOutside() {
        return this instanceof AutoSyncReenabledOutside;
    }

    /**
     * This value as the {@code auto_sync_reenabled_outside} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AutoSyncReenabledOutside asAutoSyncReenabledOutside() {
        if (this instanceof AutoSyncReenabledOutside) {
            return (AutoSyncReenabledOutside) this;
        }
        throw new IllegalStateException("not the auto_sync_reenabled_outside variant: " + kind());
    }

    /**
     * Whether this is the {@code revision_reverted} variant.
     *
     * @return whether it is
     */
    public final boolean isRevisionReverted() {
        return this instanceof RevisionReverted;
    }

    /**
     * This value as the {@code revision_reverted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RevisionReverted asRevisionReverted() {
        if (this instanceof RevisionReverted) {
            return (RevisionReverted) this;
        }
        throw new IllegalStateException("not the revision_reverted variant: " + kind());
    }

    /**
     * Whether this is the {@code paused_outside_hyperfluid} variant.
     *
     * @return whether it is
     */
    public final boolean isPausedOutsideHyperfluid() {
        return this instanceof PausedOutsideHyperfluid;
    }

    /**
     * This value as the {@code paused_outside_hyperfluid} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PausedOutsideHyperfluid asPausedOutsideHyperfluid() {
        if (this instanceof PausedOutsideHyperfluid) {
            return (PausedOutsideHyperfluid) this;
        }
        throw new IllegalStateException("not the paused_outside_hyperfluid variant: " + kind());
    }

    /**
     * Whether this is the {@code sync_deferred} variant.
     *
     * @return whether it is
     */
    public final boolean isSyncDeferred() {
        return this instanceof SyncDeferred;
    }

    /**
     * This value as the {@code sync_deferred} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SyncDeferred asSyncDeferred() {
        if (this instanceof SyncDeferred) {
            return (SyncDeferred) this;
        }
        throw new IllegalStateException("not the sync_deferred variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code auto_sync_reenabled_outside} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAutoSyncReenabledOutside(ArgocdNoticeAutoSyncReenabledOutsideVariant value);

        /**
         * Visits the {@code revision_reverted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRevisionReverted(ArgocdNoticeRevisionRevertedVariant value);

        /**
         * Visits the {@code paused_outside_hyperfluid} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPausedOutsideHyperfluid(ArgocdNoticePausedOutsideHyperfluidVariant value);

        /**
         * Visits the {@code sync_deferred} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSyncDeferred(ArgocdNoticeSyncDeferredVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ArgocdNotice variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdNotice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdNotice fromJson(String json) {
        return Utils.parse(json, ArgocdNotice.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code auto_sync_reenabled_outside} variant. */
    @JsonTypeName("auto_sync_reenabled_outside")
    public static final class AutoSyncReenabledOutside extends ArgocdNotice {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdNoticeAutoSyncReenabledOutsideVariant data;

        private AutoSyncReenabledOutside() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AutoSyncReenabledOutside(ArgocdNoticeAutoSyncReenabledOutsideVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AutoSyncReenabledOutside of(
                ArgocdNoticeAutoSyncReenabledOutsideVariant data) {
            return new AutoSyncReenabledOutside(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "auto_sync_reenabled_outside";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdNoticeAutoSyncReenabledOutsideVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AutoSyncReenabledOutside that = (AutoSyncReenabledOutside) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AutoSyncReenabledOutside{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAutoSyncReenabledOutside(data);
        }
    }

    /** The {@code revision_reverted} variant. */
    @JsonTypeName("revision_reverted")
    public static final class RevisionReverted extends ArgocdNotice {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdNoticeRevisionRevertedVariant data;

        private RevisionReverted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RevisionReverted(ArgocdNoticeRevisionRevertedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RevisionReverted of(ArgocdNoticeRevisionRevertedVariant data) {
            return new RevisionReverted(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "revision_reverted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdNoticeRevisionRevertedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RevisionReverted that = (RevisionReverted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RevisionReverted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRevisionReverted(data);
        }
    }

    /** The {@code paused_outside_hyperfluid} variant. */
    @JsonTypeName("paused_outside_hyperfluid")
    public static final class PausedOutsideHyperfluid extends ArgocdNotice {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdNoticePausedOutsideHyperfluidVariant data;

        private PausedOutsideHyperfluid() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PausedOutsideHyperfluid(ArgocdNoticePausedOutsideHyperfluidVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PausedOutsideHyperfluid of(ArgocdNoticePausedOutsideHyperfluidVariant data) {
            return new PausedOutsideHyperfluid(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "paused_outside_hyperfluid";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdNoticePausedOutsideHyperfluidVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PausedOutsideHyperfluid that = (PausedOutsideHyperfluid) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PausedOutsideHyperfluid{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPausedOutsideHyperfluid(data);
        }
    }

    /** The {@code sync_deferred} variant. */
    @JsonTypeName("sync_deferred")
    public static final class SyncDeferred extends ArgocdNotice {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdNoticeSyncDeferredVariant data;

        private SyncDeferred() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SyncDeferred(ArgocdNoticeSyncDeferredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SyncDeferred of(ArgocdNoticeSyncDeferredVariant data) {
            return new SyncDeferred(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "sync_deferred";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdNoticeSyncDeferredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SyncDeferred that = (SyncDeferred) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SyncDeferred{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSyncDeferred(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ArgocdNotice {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
