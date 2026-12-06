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
/// Who wrote the access, and how.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(AccessOriginConverter))]
public abstract partial record AccessOrigin
{
    private AccessOrigin() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>request</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Request(AccessOriginRequestVariant Value) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "request";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Request"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AccessOrigin(AccessOriginRequestVariant value) => new Request(value);

    /// <summary>The <c>direct</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Direct(AccessOriginDirectVariant Value) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "direct";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Direct"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AccessOrigin(AccessOriginDirectVariant value) => new Direct(value);

    /// <summary>The <c>invitation</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Invitation(AccessOriginInvitationVariant Value) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "invitation";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Invitation"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AccessOrigin(AccessOriginInvitationVariant value) => new Invitation(value);

    /// <summary>The <c>system</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record System(AccessOriginSystemVariant Value) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "system";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="System"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AccessOrigin(AccessOriginSystemVariant value) => new System(value);

    /// <summary>The <c>unknown</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Unknown(AccessOriginUnknownVariant Value) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => "unknown";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Unknown"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AccessOrigin(AccessOriginUnknownVariant value) => new Unknown(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : AccessOrigin
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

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

internal sealed class AccessOriginConverter : JsonConverter<AccessOrigin>
{
    public override AccessOrigin Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "request" => new AccessOrigin.Request(Json.Deserialize<AccessOriginRequestVariant>(root, options)),
            "direct" => new AccessOrigin.Direct(Json.Deserialize<AccessOriginDirectVariant>(root, options)),
            "invitation" => new AccessOrigin.Invitation(Json.Deserialize<AccessOriginInvitationVariant>(root, options)),
            "system" => new AccessOrigin.System(Json.Deserialize<AccessOriginSystemVariant>(root, options)),
            "unknown" => new AccessOrigin.Unknown(Json.Deserialize<AccessOriginUnknownVariant>(root, options)),
            var tag => new AccessOrigin.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, AccessOrigin value, JsonSerializerOptions options)
    {
        if (value is AccessOrigin.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case AccessOrigin.Request variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AccessOrigin.Direct variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AccessOrigin.Invitation variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AccessOrigin.System variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AccessOrigin.Unknown variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
