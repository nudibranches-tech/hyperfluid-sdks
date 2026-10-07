// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateSignupRequestBody</c> object.</summary>
public sealed partial record CreateSignupRequestBody
{
    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>The <c>intended_use</c> property.</summary>
    [JsonPropertyName("intended_use")]
    public required IntendedUse IntendedUse { get; init; }

    /// <summary>
    /// Company/institution name; expected (but not strictly required) when
    /// <c>requester_kind</c> isn't <c>personal</c>.
    /// </summary>
    [JsonPropertyName("organization_name")]
    public string? OrganizationName { get; init; }

    /// <summary>The <c>requested_size</c> property.</summary>
    [JsonPropertyName("requested_size")]
    public required RequestedSize RequestedSize { get; init; }

    /// <summary>The <c>requester_kind</c> property.</summary>
    [JsonPropertyName("requester_kind")]
    public required RequesterKind RequesterKind { get; init; }

    /// <summary>The <c>use_case</c> property.</summary>
    [JsonPropertyName("use_case")]
    public required string UseCase { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSignupRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(IntendedUse, other.IntendedUse)
        && global::Hyperfluid.Equality.Equal(OrganizationName, other.OrganizationName)
        && global::Hyperfluid.Equality.Equal(RequestedSize, other.RequestedSize)
        && global::Hyperfluid.Equality.Equal(RequesterKind, other.RequesterKind)
        && global::Hyperfluid.Equality.Equal(UseCase, other.UseCase)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(IntendedUse));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationName));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedSize));
        hash.Add(global::Hyperfluid.Equality.Hash(RequesterKind));
        hash.Add(global::Hyperfluid.Equality.Hash(UseCase));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
