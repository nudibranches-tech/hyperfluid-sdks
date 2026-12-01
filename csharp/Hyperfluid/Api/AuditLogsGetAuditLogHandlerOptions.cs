// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuditLogsApi.GetAuditLogHandlerAsync"/>.</summary>
public sealed record AuditLogsGetAuditLogHandlerOptions
{
    /// <summary>
    /// <c>query</c> or <c>event</c>; anything else is a 400
    /// </summary>
    public string? Kind { get; init; }

    /// <summary>
    /// <c>trino</c> | <c>s3-gateway</c> | <c>console</c> | a data-dock type; unknown matches nothing, empty is a 400
    /// </summary>
    public string? Source { get; init; }

    /// <summary>
    /// Actor, as a console user id (not an OIDC subject)
    /// </summary>
    public Guid? UserId { get; init; }

    /// <summary>
    /// Actor, as a console service_accounts id; ignored if <c>user_id</c> is also set
    /// </summary>
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// Actor: all of the platform's own provisioned clients in this org; ignored if <c>user_id</c> or <c>service_account_id</c> is set
    /// </summary>
    public bool? Platform { get; init; }

    /// <summary>
    /// Only rows of this event type; any type but <c>data_dock_opa_evaluation</c> excludes query rows
    /// </summary>
    public AuditLogEventType? EventType { get; init; }

    /// <summary>
    /// Only object-storage gateway decisions served over this protocol (<c>s3</c> or <c>sftp</c>)
    /// </summary>
    public AuditLogProtocol? Protocol { get; init; }

    /// <summary>
    /// Only SFTP session events and SFTP decisions of this login (as recorded, verified or not); empty is a 400
    /// </summary>
    public string? Login { get; init; }

    /// <summary>
    /// Only SFTP session events and SFTP decisions of this session; empty is a 400
    /// </summary>
    public string? SessionId { get; init; }

    /// <summary>
    /// Start of the time window (ISO 8601). Defaults to 7 days before <c>to</c> (or now); the response's <c>window_start</c> says what was applied
    /// </summary>
    public string? From { get; init; }

    /// <summary>
    /// End of the time window (ISO 8601)
    /// </summary>
    public string? To { get; init; }

    /// <summary>
    /// The <c>next_cursor</c> of the previous page, unchanged; omit for the newest page
    /// </summary>
    public string? Cursor { get; init; }

    /// <summary>
    /// Page size (default 50, clamped to 1..=200)
    /// </summary>
    public long? Limit { get; init; }
}
