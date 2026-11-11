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
/// A SAML 2.0 upstream provider (Microsoft Entra ID, ADFS, Okta…).
/// </summary>
public sealed partial record SamlSettings
{
    /// <summary>
    /// Assertion attribute imported as the user's email.
    /// </summary>
    [JsonPropertyName("email_attribute")]
    public string? EmailAttribute { get; init; }

    /// <summary>The <c>first_name_attribute</c> property.</summary>
    [JsonPropertyName("first_name_attribute")]
    public string? FirstNameAttribute { get; init; }

    /// <summary>
    /// The upstream provider's entity ID (Entra: <c>https://sts.windows.net/&lt;tenant&gt;/</c>).
    /// </summary>
    [JsonPropertyName("idp_entity_id")]
    public required string IdpEntityId { get; init; }

    /// <summary>The <c>last_name_attribute</c> property.</summary>
    [JsonPropertyName("last_name_attribute")]
    public string? LastNameAttribute { get; init; }

    /// <summary>The <c>name_id_format</c> property.</summary>
    [JsonPropertyName("name_id_format")]
    public SamlNameIdFormat? NameIdFormat { get; init; }

    /// <summary>
    /// Assertion attribute identifying the user. Absent means the Subject NameID.
    /// </summary>
    [JsonPropertyName("principal_attribute")]
    public string? PrincipalAttribute { get; init; }

    /// <summary>
    /// X.509 certificates the assertions are signed with, as PEM or base64 DER.
    /// At least one: unsigned assertions are refused. Read back as base64 DER.
    /// </summary>
    [JsonPropertyName("signing_certificates")]
    public required IReadOnlyList<string> SigningCertificates { get; init; }

    /// <summary>The <c>single_logout_service_url</c> property.</summary>
    [JsonPropertyName("single_logout_service_url")]
    public string? SingleLogoutServiceUrl { get; init; }

    /// <summary>The <c>single_sign_on_service_url</c> property.</summary>
    [JsonPropertyName("single_sign_on_service_url")]
    public required string SingleSignOnServiceUrl { get; init; }

    /// <summary>
    /// Entity ID presented to the provider. Absent means the organization realm's
    /// issuer URL (<c>&lt;keycloak&gt;/realms/&lt;organization&gt;</c>).
    /// </summary>
    [JsonPropertyName("sp_entity_id")]
    public string? SpEntityId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SamlSettings? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EmailAttribute, other.EmailAttribute)
        && global::Hyperfluid.Equality.Equal(FirstNameAttribute, other.FirstNameAttribute)
        && global::Hyperfluid.Equality.Equal(IdpEntityId, other.IdpEntityId)
        && global::Hyperfluid.Equality.Equal(LastNameAttribute, other.LastNameAttribute)
        && global::Hyperfluid.Equality.Equal(NameIdFormat, other.NameIdFormat)
        && global::Hyperfluid.Equality.Equal(PrincipalAttribute, other.PrincipalAttribute)
        && global::Hyperfluid.Equality.Equal(SigningCertificates, other.SigningCertificates)
        && global::Hyperfluid.Equality.Equal(SingleLogoutServiceUrl, other.SingleLogoutServiceUrl)
        && global::Hyperfluid.Equality.Equal(SingleSignOnServiceUrl, other.SingleSignOnServiceUrl)
        && global::Hyperfluid.Equality.Equal(SpEntityId, other.SpEntityId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EmailAttribute));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstNameAttribute));
        hash.Add(global::Hyperfluid.Equality.Hash(IdpEntityId));
        hash.Add(global::Hyperfluid.Equality.Hash(LastNameAttribute));
        hash.Add(global::Hyperfluid.Equality.Hash(NameIdFormat));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalAttribute));
        hash.Add(global::Hyperfluid.Equality.Hash(SigningCertificates));
        hash.Add(global::Hyperfluid.Equality.Hash(SingleLogoutServiceUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SingleSignOnServiceUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SpEntityId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
