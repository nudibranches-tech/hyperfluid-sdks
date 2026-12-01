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
/// A policy value, tagged with its kind so a stored value that no longer
/// matches its policy's kind is detected instead of misread.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(SecurityPolicyValueConverter))]
public abstract partial record SecurityPolicyValue
{
    private SecurityPolicyValue() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>bool</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Bool(SecurityPolicyValueBoolVariant Value) : SecurityPolicyValue
    {
        /// <inheritdoc/>
        public override string Type => "bool";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Bool"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecurityPolicyValue(SecurityPolicyValueBoolVariant value) => new Bool(value);

    /// <summary>The <c>choice</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Choice(SecurityPolicyValueChoiceVariant Value) : SecurityPolicyValue
    {
        /// <inheritdoc/>
        public override string Type => "choice";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Choice"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecurityPolicyValue(SecurityPolicyValueChoiceVariant value) => new Choice(value);

    /// <summary>The <c>string_list</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record StringList(SecurityPolicyValueStringListVariant Value) : SecurityPolicyValue
    {
        /// <inheritdoc/>
        public override string Type => "string_list";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="StringList"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecurityPolicyValue(SecurityPolicyValueStringListVariant value) =>
        new StringList(value);

    /// <summary>The <c>integer</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Integer(SecurityPolicyValueIntegerVariant Value) : SecurityPolicyValue
    {
        /// <inheritdoc/>
        public override string Type => "integer";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Integer"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator SecurityPolicyValue(SecurityPolicyValueIntegerVariant value) => new Integer(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : SecurityPolicyValue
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

internal sealed class SecurityPolicyValueConverter : JsonConverter<SecurityPolicyValue>
{
    public override SecurityPolicyValue Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "bool" => new SecurityPolicyValue.Bool(Json.Deserialize<SecurityPolicyValueBoolVariant>(root, options)),
            "choice" => new SecurityPolicyValue.Choice(
                Json.Deserialize<SecurityPolicyValueChoiceVariant>(root, options)
            ),
            "string_list" => new SecurityPolicyValue.StringList(
                Json.Deserialize<SecurityPolicyValueStringListVariant>(root, options)
            ),
            "integer" => new SecurityPolicyValue.Integer(
                Json.Deserialize<SecurityPolicyValueIntegerVariant>(root, options)
            ),
            var tag => new SecurityPolicyValue.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, SecurityPolicyValue value, JsonSerializerOptions options)
    {
        if (value is SecurityPolicyValue.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case SecurityPolicyValue.Bool variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SecurityPolicyValue.Choice variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SecurityPolicyValue.StringList variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case SecurityPolicyValue.Integer variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
