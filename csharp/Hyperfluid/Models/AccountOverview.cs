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
/// The caller's own account in the organization's identity realm.
/// </summary>
public sealed partial record AccountOverview
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public DateTimeOffset? CreatedAt { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public string? Email { get; init; }

    /// <summary>The <c>first_name</c> property.</summary>
    [JsonPropertyName("first_name")]
    public string? FirstName { get; init; }

    /// <summary>
    /// The organization's enabled identity providers, plus any other the account is linked to.
    /// </summary>
    [JsonPropertyName("identity_providers")]
    public required IReadOnlyList<AccountIdentityProvider> IdentityProviders { get; init; }

    /// <summary>The <c>last_name</c> property.</summary>
    [JsonPropertyName("last_name")]
    public string? LastName { get; init; }

    /// <summary>
    /// The organization requires every member to use an authenticator app.
    /// </summary>
    [JsonPropertyName("mfa_required")]
    public required bool MfaRequired { get; init; }

    /// <summary>
    /// Registered authenticator apps (TOTP).
    /// </summary>
    [JsonPropertyName("otp_authenticators")]
    public required IReadOnlyList<AccountCredential> OtpAuthenticators { get; init; }

    /// <summary>The <c>password</c> property.</summary>
    [JsonPropertyName("password")]
    public AccountPassword? Password { get; init; }

    /// <summary>The <c>username</c> property.</summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccountOverview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(FirstName, other.FirstName)
        && global::Hyperfluid.Equality.Equal(IdentityProviders, other.IdentityProviders)
        && global::Hyperfluid.Equality.Equal(LastName, other.LastName)
        && global::Hyperfluid.Equality.Equal(MfaRequired, other.MfaRequired)
        && global::Hyperfluid.Equality.Equal(OtpAuthenticators, other.OtpAuthenticators)
        && global::Hyperfluid.Equality.Equal(Password, other.Password)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstName));
        hash.Add(global::Hyperfluid.Equality.Hash(IdentityProviders));
        hash.Add(global::Hyperfluid.Equality.Hash(LastName));
        hash.Add(global::Hyperfluid.Equality.Hash(MfaRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(OtpAuthenticators));
        hash.Add(global::Hyperfluid.Equality.Hash(Password));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
