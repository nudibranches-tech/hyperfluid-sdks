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
/// Signing in to one database with the organization account, for the caller.
/// </summary>
public sealed partial record IdentityLoginInfo
{
    /// <summary>
    /// The organization's <c>managed_postgresql_identity_login</c> security rule.
    /// </summary>
    [JsonPropertyName("allowed_by_rule")]
    public required bool AllowedByRule { get; init; }

    /// <summary>
    /// Whether the database can offer it: <c>false</c> comes with a reason.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// The certificate authority of the server, to verify it with.
    /// </summary>
    [JsonPropertyName("ca_pem")]
    public string? CaPem { get; init; }

    /// <summary>
    /// A libpq connection string for the caller, once the role is ready. It
    /// holds no secret, and expects <c>ca_pem</c> in the file <c>sslrootcert</c> names.
    /// Absent while a temporary password is in force.
    /// </summary>
    [JsonPropertyName("conninfo")]
    public string? Conninfo { get; init; }

    /// <summary>The <c>database</c> property.</summary>
    [JsonPropertyName("database")]
    public required string Database { get; init; }

    /// <summary>
    /// Whether the database asks for it (<c>identity_login</c> on the database).
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>endpoints</c> property.</summary>
    [JsonPropertyName("endpoints")]
    public required IReadOnlyList<IdentityLoginEndpoint> Endpoints { get; init; }

    /// <summary>The <c>level</c> property.</summary>
    [JsonPropertyName("level")]
    public IdentityLoginLevel? Level { get; init; }

    /// <summary>The <c>oauth_client_id</c> property.</summary>
    [JsonPropertyName("oauth_client_id")]
    public required string OauthClientId { get; init; }

    /// <summary>The <c>oauth_issuer</c> property.</summary>
    [JsonPropertyName("oauth_issuer")]
    public required string OauthIssuer { get; init; }

    /// <summary>The <c>oauth_scope</c> property.</summary>
    [JsonPropertyName("oauth_scope")]
    public required string OauthScope { get; init; }

    /// <summary>
    /// The servers do not take the sign-in yet: the platform checks its
    /// validator, or they restart with it.
    /// </summary>
    [JsonPropertyName("preparing")]
    public required bool Preparing { get; init; }

    /// <summary>
    /// The database was not brought in line for some minutes: an access taken
    /// away meanwhile may still be open in connections already made.
    /// </summary>
    [JsonPropertyName("revocation_stale")]
    public required bool RevocationStale { get; init; }

    /// <summary>
    /// The caller's database role, once enrolled.
    /// </summary>
    [JsonPropertyName("role_name")]
    public string? RoleName { get; init; }

    /// <summary>The <c>role_state</c> property.</summary>
    [JsonPropertyName("role_state")]
    public required IdentityRoleState RoleState { get; init; }

    /// <summary>The <c>temporary_password</c> property.</summary>
    [JsonPropertyName("temporary_password")]
    public required TemporaryPasswordInfo TemporaryPassword { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public IdentityLoginUnavailableReason? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IdentityLoginInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedByRule, other.AllowedByRule)
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(CaPem, other.CaPem)
        && global::Hyperfluid.Equality.Equal(Conninfo, other.Conninfo)
        && global::Hyperfluid.Equality.Equal(Database, other.Database)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Endpoints, other.Endpoints)
        && global::Hyperfluid.Equality.Equal(Level, other.Level)
        && global::Hyperfluid.Equality.Equal(OauthClientId, other.OauthClientId)
        && global::Hyperfluid.Equality.Equal(OauthIssuer, other.OauthIssuer)
        && global::Hyperfluid.Equality.Equal(OauthScope, other.OauthScope)
        && global::Hyperfluid.Equality.Equal(Preparing, other.Preparing)
        && global::Hyperfluid.Equality.Equal(RevocationStale, other.RevocationStale)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(RoleState, other.RoleState)
        && global::Hyperfluid.Equality.Equal(TemporaryPassword, other.TemporaryPassword)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedByRule));
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(CaPem));
        hash.Add(global::Hyperfluid.Equality.Hash(Conninfo));
        hash.Add(global::Hyperfluid.Equality.Hash(Database));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoints));
        hash.Add(global::Hyperfluid.Equality.Hash(Level));
        hash.Add(global::Hyperfluid.Equality.Hash(OauthClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(OauthIssuer));
        hash.Add(global::Hyperfluid.Equality.Hash(OauthScope));
        hash.Add(global::Hyperfluid.Equality.Hash(Preparing));
        hash.Add(global::Hyperfluid.Equality.Hash(RevocationStale));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleState));
        hash.Add(global::Hyperfluid.Equality.Hash(TemporaryPassword));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
