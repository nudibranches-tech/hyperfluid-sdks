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
/// What a SAML metadata document says about the provider, to prefill a form.
/// </summary>
public sealed partial record SamlMetadata
{
    /// <summary>The <c>idp_entity_id</c> property.</summary>
    [JsonPropertyName("idp_entity_id")]
    public string? IdpEntityId { get; init; }

    /// <summary>The <c>name_id_format</c> property.</summary>
    [JsonPropertyName("name_id_format")]
    public SamlNameIdFormat? NameIdFormat { get; init; }

    /// <summary>
    /// Base64 DER bodies.
    /// </summary>
    [JsonPropertyName("signing_certificates")]
    public required IReadOnlyList<string> SigningCertificates { get; init; }

    /// <summary>The <c>single_logout_service_url</c> property.</summary>
    [JsonPropertyName("single_logout_service_url")]
    public string? SingleLogoutServiceUrl { get; init; }

    /// <summary>The <c>single_sign_on_service_url</c> property.</summary>
    [JsonPropertyName("single_sign_on_service_url")]
    public string? SingleSignOnServiceUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SamlMetadata? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(IdpEntityId, other.IdpEntityId)
        && global::Hyperfluid.Equality.Equal(NameIdFormat, other.NameIdFormat)
        && global::Hyperfluid.Equality.Equal(SigningCertificates, other.SigningCertificates)
        && global::Hyperfluid.Equality.Equal(SingleLogoutServiceUrl, other.SingleLogoutServiceUrl)
        && global::Hyperfluid.Equality.Equal(SingleSignOnServiceUrl, other.SingleSignOnServiceUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(IdpEntityId));
        hash.Add(global::Hyperfluid.Equality.Hash(NameIdFormat));
        hash.Add(global::Hyperfluid.Equality.Hash(SigningCertificates));
        hash.Add(global::Hyperfluid.Equality.Hash(SingleLogoutServiceUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SingleSignOnServiceUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
