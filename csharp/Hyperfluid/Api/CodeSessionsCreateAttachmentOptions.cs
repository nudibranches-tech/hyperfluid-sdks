// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="CodeSessionsApi.CreateAttachmentAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record CodeSessionsCreateAttachmentOptions
{
    /// <summary>
    /// The file's name as the user knows it. Cleaned of separators, control
    /// and invisible characters and leading dots; the response gives the name
    /// kept.
    /// </summary>
    public required string Name { get; init; }
}
