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
/// The answer of an edit of a pending invitation's access.
/// </summary>
/// <remarks>
/// <c>invite_url</c> is the new link of a <c>link</c> invitation whose token was rotated because the
/// edit widened it, and only when the editor may hand out every row of the result.
/// </remarks>
public sealed partial record UpdatedInvitationAccess
{
    /// <summary>The <c>access_mode</c> property.</summary>
    [JsonPropertyName("access_mode")]
    public AccessMode? AccessMode { get; init; }

    /// <summary>The <c>access_summary</c> property.</summary>
    [JsonPropertyName("access_summary")]
    public InvitationAccessSummary? AccessSummary { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>delivery</c> property.</summary>
    [JsonPropertyName("delivery")]
    public InvitationDelivery? Delivery { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>
    /// Why the latest attempt failed, set only when <c>email_status</c> is <c>failed</c>.
    /// </summary>
    [JsonPropertyName("email_error")]
    public string? EmailError { get; init; }

    /// <summary>
    /// When the invitation e-mail was last attempted, <c>None</c> before any attempt.
    /// </summary>
    [JsonPropertyName("email_last_attempt_at")]
    public DateTimeOffset? EmailLastAttemptAt { get; init; }

    /// <summary>The <c>email_status</c> property.</summary>
    [JsonPropertyName("email_status")]
    public required InvitationEmailStatus EmailStatus { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// <c>None</c> for invitations sent by the platform cockpit, whose admins are
    /// not console users.
    /// </summary>
    [JsonPropertyName("invited_by")]
    public Guid? InvitedBy { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public InvitationKind? Kind { get; init; }

    /// <summary>
    /// When a shareable link was last generated for this invitation.
    /// </summary>
    [JsonPropertyName("link_generated_at")]
    public DateTimeOffset? LinkGeneratedAt { get; init; }

    /// <summary>
    /// Who last generated a shareable link: the console user's email, or the
    /// platform label for owner invitations (the admin is logged by the cockpit).
    /// </summary>
    [JsonPropertyName("link_generated_by")]
    public string? LinkGeneratedBy { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>responded_at</c> property.</summary>
    [JsonPropertyName("responded_at")]
    public DateTimeOffset? RespondedAt { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public Guid? RoleId { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>invite_url</c> property.</summary>
    [JsonPropertyName("invite_url")]
    public string? InviteUrl { get; init; }

    /// <summary>
    /// The token changed: a link shared before no longer works.
    /// </summary>
    [JsonPropertyName("token_rotated")]
    public required bool TokenRotated { get; init; }

    /// <summary>
    /// A row, an environment or a group was added.
    /// </summary>
    [JsonPropertyName("widened")]
    public required bool Widened { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatedInvitationAccess? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessMode, other.AccessMode)
        && global::Hyperfluid.Equality.Equal(AccessSummary, other.AccessSummary)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Delivery, other.Delivery)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(EmailError, other.EmailError)
        && global::Hyperfluid.Equality.Equal(EmailLastAttemptAt, other.EmailLastAttemptAt)
        && global::Hyperfluid.Equality.Equal(EmailStatus, other.EmailStatus)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InvitedBy, other.InvitedBy)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LinkGeneratedAt, other.LinkGeneratedAt)
        && global::Hyperfluid.Equality.Equal(LinkGeneratedBy, other.LinkGeneratedBy)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RespondedAt, other.RespondedAt)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(InviteUrl, other.InviteUrl)
        && global::Hyperfluid.Equality.Equal(TokenRotated, other.TokenRotated)
        && global::Hyperfluid.Equality.Equal(Widened, other.Widened)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessMode));
        hash.Add(global::Hyperfluid.Equality.Hash(AccessSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Delivery));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(EmailError));
        hash.Add(global::Hyperfluid.Equality.Hash(EmailLastAttemptAt));
        hash.Add(global::Hyperfluid.Equality.Hash(EmailStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InvitedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LinkGeneratedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LinkGeneratedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RespondedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(InviteUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenRotated));
        hash.Add(global::Hyperfluid.Equality.Hash(Widened));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
