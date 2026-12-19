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
/// Where a role binding of a member applies.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(MemberRoleScopeConverter))]
public abstract partial record MemberRoleScope
{
    private MemberRoleScope() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>organization</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Organization(MemberRoleScopeOrganizationVariant Value) : MemberRoleScope
    {
        /// <inheritdoc/>
        public override string Type => "organization";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Organization"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MemberRoleScope(MemberRoleScopeOrganizationVariant value) =>
        new Organization(value);

    /// <summary>The <c>environment</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Environment(MemberRoleScopeEnvironmentVariant Value) : MemberRoleScope
    {
        /// <inheritdoc/>
        public override string Type => "environment";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Environment"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MemberRoleScope(MemberRoleScopeEnvironmentVariant value) => new Environment(value);

    /// <summary>The <c>other</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Other(MemberRoleScopeOtherVariant Value) : MemberRoleScope
    {
        /// <inheritdoc/>
        public override string Type => "other";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Other"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MemberRoleScope(MemberRoleScopeOtherVariant value) => new Other(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : MemberRoleScope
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

internal sealed class MemberRoleScopeConverter : JsonConverter<MemberRoleScope>
{
    public override MemberRoleScope Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "organization" => new MemberRoleScope.Organization(
                Json.Deserialize<MemberRoleScopeOrganizationVariant>(root, options)
            ),
            "environment" => new MemberRoleScope.Environment(
                Json.Deserialize<MemberRoleScopeEnvironmentVariant>(root, options)
            ),
            "other" => new MemberRoleScope.Other(Json.Deserialize<MemberRoleScopeOtherVariant>(root, options)),
            var tag => new MemberRoleScope.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, MemberRoleScope value, JsonSerializerOptions options)
    {
        if (value is MemberRoleScope.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case MemberRoleScope.Organization variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MemberRoleScope.Environment variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MemberRoleScope.Other variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
