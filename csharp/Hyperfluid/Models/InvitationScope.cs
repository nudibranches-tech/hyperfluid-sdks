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
/// Where a role applies. The client names environments by id only: the server reads the
/// slug it binds to from the environment itself.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(InvitationScopeConverter))]
public abstract partial record InvitationScope
{
    private InvitationScope() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>organization</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Organization(InvitationScopeOrganizationVariant Value) : InvitationScope
    {
        /// <inheritdoc/>
        public override string Type => "organization";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Organization"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InvitationScope(InvitationScopeOrganizationVariant value) =>
        new Organization(value);

    /// <summary>The <c>environments</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Environments(InvitationScopeEnvironmentsVariant Value) : InvitationScope
    {
        /// <inheritdoc/>
        public override string Type => "environments";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Environments"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator InvitationScope(InvitationScopeEnvironmentsVariant value) =>
        new Environments(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : InvitationScope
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

internal sealed class InvitationScopeConverter : JsonConverter<InvitationScope>
{
    public override InvitationScope Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "organization" => new InvitationScope.Organization(
                Json.Deserialize<InvitationScopeOrganizationVariant>(root, options)
            ),
            "environments" => new InvitationScope.Environments(
                Json.Deserialize<InvitationScopeEnvironmentsVariant>(root, options)
            ),
            var tag => new InvitationScope.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, InvitationScope value, JsonSerializerOptions options)
    {
        if (value is InvitationScope.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case InvitationScope.Organization variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case InvitationScope.Environments variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
