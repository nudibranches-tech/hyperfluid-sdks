// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Discriminated union for pipeline *config update* requests.
/// </summary>
/// <remarks>
/// <para>
/// Deliberately not every [<c>CreatePipelineRequestV2</c>] variant: it only grows a
/// case once an editor for that pipeline type exists, so the exhaustive
/// <c>match</c> this type's methods use can never silently no-op a variant nobody
/// wired up yet. SharePoint and GDrive are the same pipeline shape with a
/// different source (see the doc comment on <c>create_sharepoint_pipeline_crd</c>),
/// so they arrived together; other pipeline types stay editable only through
/// [<c>UpdatePipelineRequest</c>]'s <c>suspend</c>/<c>max_duration_minutes</c> until they get
/// their own editor.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(UpdatePipelineConfigRequestConverter))]
public abstract partial record UpdatePipelineConfigRequest
{
    private UpdatePipelineConfigRequest() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>share_point</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SharePoint(UpdatePipelineConfigRequestSharePointVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "share_point";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SharePoint"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestSharePointVariant value) =>
        new SharePoint(value);

    /// <summary>The <c>g_drive</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record GDrive(UpdatePipelineConfigRequestGDriveVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "g_drive";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="GDrive"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestGDriveVariant value) =>
        new GDrive(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class UpdatePipelineConfigRequestConverter : JsonConverter<UpdatePipelineConfigRequest>
{
    public override UpdatePipelineConfigRequest Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "share_point" => new UpdatePipelineConfigRequest.SharePoint(
                Json.Deserialize<UpdatePipelineConfigRequestSharePointVariant>(root, options)
            ),
            "g_drive" => new UpdatePipelineConfigRequest.GDrive(
                Json.Deserialize<UpdatePipelineConfigRequestGDriveVariant>(root, options)
            ),
            var tag => new UpdatePipelineConfigRequest.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, UpdatePipelineConfigRequest value, JsonSerializerOptions options)
    {
        if (value is UpdatePipelineConfigRequest.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case UpdatePipelineConfigRequest.SharePoint variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.GDrive variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
