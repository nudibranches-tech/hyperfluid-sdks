// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(DataDockKindExternalResponseConverter))]
public abstract partial record DataDockKindExternalResponse
{
    private DataDockKindExternalResponse() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>TrinoInternal</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TrinoInternal(DataDockKindExternalResponseTrinoInternalVariant Value)
        : DataDockKindExternalResponse
    {
        /// <inheritdoc/>
        public override string Type => "TrinoInternal";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="TrinoInternal"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DataDockKindExternalResponse(
        DataDockKindExternalResponseTrinoInternalVariant value
    ) => new TrinoInternal(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : DataDockKindExternalResponse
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

internal sealed class DataDockKindExternalResponseConverter : JsonConverter<DataDockKindExternalResponse>
{
    public override DataDockKindExternalResponse Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "TrinoInternal" => new DataDockKindExternalResponse.TrinoInternal(
                Json.Deserialize<DataDockKindExternalResponseTrinoInternalVariant>(root, options)
            ),
            var tag => new DataDockKindExternalResponse.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, DataDockKindExternalResponse value, JsonSerializerOptions options)
    {
        if (value is DataDockKindExternalResponse.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case DataDockKindExternalResponse.TrinoInternal variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
