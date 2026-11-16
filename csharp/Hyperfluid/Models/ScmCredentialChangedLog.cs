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
/// Audit payload for a change to a dev workstation's git credential. The actor
/// is the enclosing request's <c>oauth_id</c>.
/// </summary>
/// <remarks>
/// Never carries a token, a username or a base URL: only the ids of the
/// secrets involved and, when known, the forge logins, which are what a
/// reviewer needs to see that a credential moved to another identity.
/// </remarks>
public sealed partial record ScmCredentialChangedLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required ScmCredentialChangeAction Action { get; init; }

    /// <summary>
    /// <c>rotate</c> only: how many live workstations of the organization use the
    /// secret. A count, never names.
    /// </summary>
    [JsonPropertyName("bound_workstations")]
    public int? BoundWorkstations { get; init; }

    /// <summary>The <c>login_after</c> property.</summary>
    [JsonPropertyName("login_after")]
    public string? LoginAfter { get; init; }

    /// <summary>
    /// <c>rotate</c> only: the login the console last verified for the secret.
    /// </summary>
    [JsonPropertyName("login_before")]
    public string? LoginBefore { get; init; }

    /// <summary>
    /// <c>replace</c> only: the secret the workstation was bound to before.
    /// </summary>
    [JsonPropertyName("old_secret_id")]
    public Guid? OldSecretId { get; init; }

    /// <summary>
    /// The secret the workstation is bound to after the change (the rotated
    /// secret for <c>rotate</c>). Absent for a minted token, which has none.
    /// </summary>
    [JsonPropertyName("secret_id")]
    public Guid? SecretId { get; init; }

    /// <summary>
    /// The workstation concerned. Absent on <c>rotate</c>, which acts on the
    /// secret and so on every workstation bound to it.
    /// </summary>
    [JsonPropertyName("workstation_id")]
    public Guid? WorkstationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScmCredentialChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(BoundWorkstations, other.BoundWorkstations)
        && global::Hyperfluid.Equality.Equal(LoginAfter, other.LoginAfter)
        && global::Hyperfluid.Equality.Equal(LoginBefore, other.LoginBefore)
        && global::Hyperfluid.Equality.Equal(OldSecretId, other.OldSecretId)
        && global::Hyperfluid.Equality.Equal(SecretId, other.SecretId)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(BoundWorkstations));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(OldSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
