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
 * Discriminated union for pipeline *config update* requests.
 *
 * <p>Deliberately not every [<code>CreatePipelineRequestV2</code>] variant: it only grows a case
 * once an editor for that pipeline type exists, so the exhaustive <code>match</code> this type's
 * methods use can never silently no-op a variant nobody wired up yet. SharePoint and GDrive are the
 * same pipeline shape with a different source (see the doc comment on <code>
 * create_sharepoint_pipeline_crd</code>), so they arrived together; other pipeline types stay
 * editable only through [<code>UpdatePipelineRequest</code>]'s <code>suspend</code>/<code>
 * max_duration_minutes</code> until they get their own editor.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = UpdatePipelineConfigRequest.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = UpdatePipelineConfigRequest.SharePoint.class, name = "share_point"),
    @JsonSubTypes.Type(value = UpdatePipelineConfigRequest.GDrive.class, name = "g_drive")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class UpdatePipelineConfigRequest {

    private UpdatePipelineConfigRequest() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code share_point} variant.
     *
     * @return whether it is
     */
    public final boolean isSharePoint() {
        return this instanceof SharePoint;
    }

    /**
     * This value as the {@code share_point} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SharePoint asSharePoint() {
        if (this instanceof SharePoint) {
            return (SharePoint) this;
        }
        throw new IllegalStateException("not the share_point variant: " + type());
    }

    /**
     * Whether this is the {@code g_drive} variant.
     *
     * @return whether it is
     */
    public final boolean isGDrive() {
        return this instanceof GDrive;
    }

    /**
     * This value as the {@code g_drive} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final GDrive asGDrive() {
        if (this instanceof GDrive) {
            return (GDrive) this;
        }
        throw new IllegalStateException("not the g_drive variant: " + type());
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
        throw new IllegalStateException("not a known variant: " + type());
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
         * Visits the {@code share_point} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSharePoint(UpdatePipelineConfigRequestSharePointVariant value);

        /**
         * Visits the {@code g_drive} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitGDrive(UpdatePipelineConfigRequestGDriveVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown UpdatePipelineConfigRequest variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code UpdatePipelineConfigRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdatePipelineConfigRequest fromJson(String json) {
        return Utils.parse(json, UpdatePipelineConfigRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code share_point} variant. */
    @JsonTypeName("share_point")
    public static final class SharePoint extends UpdatePipelineConfigRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private UpdatePipelineConfigRequestSharePointVariant data;

        private SharePoint() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SharePoint(UpdatePipelineConfigRequestSharePointVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SharePoint of(UpdatePipelineConfigRequestSharePointVariant data) {
            return new SharePoint(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "share_point";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public UpdatePipelineConfigRequestSharePointVariant data() {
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
            SharePoint that = (SharePoint) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SharePoint{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSharePoint(data);
        }
    }

    /** The {@code g_drive} variant. */
    @JsonTypeName("g_drive")
    public static final class GDrive extends UpdatePipelineConfigRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private UpdatePipelineConfigRequestGDriveVariant data;

        private GDrive() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public GDrive(UpdatePipelineConfigRequestGDriveVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static GDrive of(UpdatePipelineConfigRequestGDriveVariant data) {
            return new GDrive(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "g_drive";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public UpdatePipelineConfigRequestGDriveVariant data() {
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
            GDrive that = (GDrive) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "GDrive{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitGDrive(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends UpdatePipelineConfigRequest {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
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
