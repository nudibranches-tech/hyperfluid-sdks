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
/// Where the backup target writes to.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(BackupTargetSourceRequestConverter))]
public abstract partial record BackupTargetSourceRequest
{
    private BackupTargetSourceRequest() { }

    /// <summary>The <c>mode</c> tag of this variant.</summary>
    public abstract string Mode { get; }

    /// <summary>The <c>internal</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Internal(BackupTargetSourceRequestInternalVariant Value) : BackupTargetSourceRequest
    {
        /// <inheritdoc/>
        public override string Mode => "internal";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Internal"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator BackupTargetSourceRequest(BackupTargetSourceRequestInternalVariant value) =>
        new Internal(value);

    /// <summary>The <c>external</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record External(BackupTargetSourceRequestExternalVariant Value) : BackupTargetSourceRequest
    {
        /// <inheritdoc/>
        public override string Mode => "external";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="External"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator BackupTargetSourceRequest(BackupTargetSourceRequestExternalVariant value) =>
        new External(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>mode</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : BackupTargetSourceRequest
    {
        /// <inheritdoc/>
        public override string Mode => Tag;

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

internal sealed class BackupTargetSourceRequestConverter : JsonConverter<BackupTargetSourceRequest>
{
    public override BackupTargetSourceRequest Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "mode") switch
        {
            "internal" => new BackupTargetSourceRequest.Internal(
                Json.Deserialize<BackupTargetSourceRequestInternalVariant>(root, options)
            ),
            "external" => new BackupTargetSourceRequest.External(
                Json.Deserialize<BackupTargetSourceRequestExternalVariant>(root, options)
            ),
            var tag => new BackupTargetSourceRequest.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, BackupTargetSourceRequest value, JsonSerializerOptions options)
    {
        if (value is BackupTargetSourceRequest.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case BackupTargetSourceRequest.Internal variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case BackupTargetSourceRequest.External variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "mode", value.Mode, fields, options);
    }
}
