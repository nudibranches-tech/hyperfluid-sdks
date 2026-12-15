// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserPoolSpec</c> object.</summary>
public sealed partial record UserPoolSpec
{
    /// <summary>The <c>branding</c> property.</summary>
    [JsonPropertyName("branding")]
    public BrandingSpec? Branding { get; init; }

    /// <summary>
    /// Pool-wide sign-in methods besides email and password.
    /// </summary>
    [JsonPropertyName("connections")]
    public IReadOnlyList<PoolConnectionSpec>? Connections { get; init; }

    /// <summary>
    /// A domain the organization proved with a <c>DomainVerification</c>, serving
    /// the pool instead of an allocated platform host. Absent = platform host.
    /// </summary>
    [JsonPropertyName("customDomain")]
    public string? CustomDomain { get; init; }

    /// <summary>
    /// Name shown on the sign-in pages and in emails.
    /// </summary>
    [JsonPropertyName("displayName")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>mfa</c> property.</summary>
    [JsonPropertyName("mfa")]
    public MfaSpec? Mfa { get; init; }

    /// <summary>The <c>organizations</c> property.</summary>
    [JsonPropertyName("organizations")]
    public OrganizationsSpec? Organizations { get; init; }

    /// <summary>
    /// Passkey sign-in. Absent = platform default.
    /// </summary>
    [JsonPropertyName("passkeys")]
    public bool? Passkeys { get; init; }

    /// <summary>The <c>passwordPolicy</c> property.</summary>
    [JsonPropertyName("passwordPolicy")]
    public PasswordPolicySpec? PasswordPolicy { get; init; }

    /// <summary>The <c>signUp</c> property.</summary>
    [JsonPropertyName("signUp")]
    public SignUpSpec? SignUp { get; init; }

    /// <summary>The <c>tokenLifetimes</c> property.</summary>
    [JsonPropertyName("tokenLifetimes")]
    public TokenLifetimesSpec? TokenLifetimes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserPoolSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branding, other.Branding)
        && global::Hyperfluid.Equality.Equal(Connections, other.Connections)
        && global::Hyperfluid.Equality.Equal(CustomDomain, other.CustomDomain)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Mfa, other.Mfa)
        && global::Hyperfluid.Equality.Equal(Organizations, other.Organizations)
        && global::Hyperfluid.Equality.Equal(Passkeys, other.Passkeys)
        && global::Hyperfluid.Equality.Equal(PasswordPolicy, other.PasswordPolicy)
        && global::Hyperfluid.Equality.Equal(SignUp, other.SignUp)
        && global::Hyperfluid.Equality.Equal(TokenLifetimes, other.TokenLifetimes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branding));
        hash.Add(global::Hyperfluid.Equality.Hash(Connections));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomain));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Mfa));
        hash.Add(global::Hyperfluid.Equality.Hash(Organizations));
        hash.Add(global::Hyperfluid.Equality.Hash(Passkeys));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(SignUp));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenLifetimes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
