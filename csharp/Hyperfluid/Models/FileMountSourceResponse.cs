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
/// Source for a file mount entry in the GET response.
/// </summary>
/// <remarks>
/// <para>
/// Mirrors <c>FileMountSource</c> in the CRD model but uses a strongly-typed
/// discriminated-union shape so the UI can branch on <c>type</c> without string
/// matching on optional fields.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(FileMountSourceResponseConverter))]
public abstract partial record FileMountSourceResponse
{
    private FileMountSourceResponse() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>Inline</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Inline(FileMountSourceResponseInlineVariant Value) : FileMountSourceResponse
    {
        /// <inheritdoc/>
        public override string Type => "Inline";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Inline"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileMountSourceResponse(FileMountSourceResponseInlineVariant value) =>
        new Inline(value);

    /// <summary>The <c>SecretManager</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SecretManager(FileMountSourceResponseSecretManagerVariant Value) : FileMountSourceResponse
    {
        /// <inheritdoc/>
        public override string Type => "SecretManager";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SecretManager"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileMountSourceResponse(FileMountSourceResponseSecretManagerVariant value) =>
        new SecretManager(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : FileMountSourceResponse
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

internal sealed class FileMountSourceResponseConverter : JsonConverter<FileMountSourceResponse>
{
    public override FileMountSourceResponse Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "Inline" => new FileMountSourceResponse.Inline(
                Json.Deserialize<FileMountSourceResponseInlineVariant>(root, options)
            ),
            "SecretManager" => new FileMountSourceResponse.SecretManager(
                Json.Deserialize<FileMountSourceResponseSecretManagerVariant>(root, options)
            ),
            var tag => new FileMountSourceResponse.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, FileMountSourceResponse value, JsonSerializerOptions options)
    {
        if (value is FileMountSourceResponse.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case FileMountSourceResponse.Inline variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case FileMountSourceResponse.SecretManager variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
