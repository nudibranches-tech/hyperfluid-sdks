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
/// OCR provider configuration for PDF processing
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(OcrProviderConfigConverter))]
public abstract partial record OcrProviderConfig
{
    private OcrProviderConfig() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>mistral</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Mistral(OcrProviderConfigMistralVariant Value) : OcrProviderConfig
    {
        /// <inheritdoc/>
        public override string Type => "mistral";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Mistral"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator OcrProviderConfig(OcrProviderConfigMistralVariant value) => new Mistral(value);

    /// <summary>The <c>local</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Local(OcrProviderConfigLocalVariant Value) : OcrProviderConfig
    {
        /// <inheritdoc/>
        public override string Type => "local";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Local"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator OcrProviderConfig(OcrProviderConfigLocalVariant value) => new Local(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : OcrProviderConfig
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

internal sealed class OcrProviderConfigConverter : JsonConverter<OcrProviderConfig>
{
    public override OcrProviderConfig Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "mistral" => new OcrProviderConfig.Mistral(
                Json.Deserialize<OcrProviderConfigMistralVariant>(root, options)
            ),
            "local" => new OcrProviderConfig.Local(Json.Deserialize<OcrProviderConfigLocalVariant>(root, options)),
            var tag => new OcrProviderConfig.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, OcrProviderConfig value, JsonSerializerOptions options)
    {
        if (value is OcrProviderConfig.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case OcrProviderConfig.Mistral variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case OcrProviderConfig.Local variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
