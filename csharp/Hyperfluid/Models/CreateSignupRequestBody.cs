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
/// The answers of the public signup form, checked against the signup page
/// settings: a required field must be answered, an optional one may be left
/// out, and a hidden one is ignored.
/// </summary>
public sealed partial record CreateSignupRequestBody
{
    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>
    /// The <c>key</c> of one of the "trial use" options the settings offer.
    /// </summary>
    [JsonPropertyName("intended_use")]
    public string? IntendedUse { get; init; }

    /// <summary>
    /// Required (at most 128 characters) when the chosen requester kind asks
    /// for an organization name; ignored otherwise.
    /// </summary>
    [JsonPropertyName("organization_name")]
    public string? OrganizationName { get; init; }

    /// <summary>
    /// The <c>key</c> of one of the size options the signup page settings offer.
    /// </summary>
    [JsonPropertyName("requested_size")]
    public required string RequestedSize { get; init; }

    /// <summary>
    /// The <c>key</c> of one of the "signing up as" options the settings offer.
    /// </summary>
    [JsonPropertyName("requester_kind")]
    public string? RequesterKind { get; init; }

    /// <summary>
    /// At most 2000 characters.
    /// </summary>
    [JsonPropertyName("use_case")]
    public string? UseCase { get; init; }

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
