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
/// [<c>InboundEmailSourceConfig</c>] for an edit.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(UpdateInboundEmailSourceConfigConverter))]
public abstract partial record UpdateInboundEmailSourceConfig
{
    private UpdateInboundEmailSourceConfig() { }

    /// <summary>The <c>transport</c> tag of this variant.</summary>
    public abstract string Transport { get; }

    /// <summary>The <c>imap</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Imap(UpdateInboundEmailSourceConfigImapVariant Value) : UpdateInboundEmailSourceConfig
    {
        /// <inheritdoc/>
        public override string Transport => "imap";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Imap"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdateInboundEmailSourceConfig(UpdateInboundEmailSourceConfigImapVariant value) =>
        new Imap(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>transport</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : UpdateInboundEmailSourceConfig
    {
        /// <inheritdoc/>
        public override string Transport => Tag;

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

internal sealed class UpdateInboundEmailSourceConfigConverter : JsonConverter<UpdateInboundEmailSourceConfig>
{
    public override UpdateInboundEmailSourceConfig Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "transport") switch
        {
            "imap" => new UpdateInboundEmailSourceConfig.Imap(
                Json.Deserialize<UpdateInboundEmailSourceConfigImapVariant>(root, options)
            ),
            var tag => new UpdateInboundEmailSourceConfig.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(
        Utf8JsonWriter writer,
        UpdateInboundEmailSourceConfig value,
        JsonSerializerOptions options
    )
    {
        if (value is UpdateInboundEmailSourceConfig.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case UpdateInboundEmailSourceConfig.Imap variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "transport", value.Transport, fields, options);
    }
}
