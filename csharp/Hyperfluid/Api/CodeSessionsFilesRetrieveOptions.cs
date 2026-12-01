// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="CodeSessionsFilesApi.RetrieveAsync"/>.</summary>
public sealed record CodeSessionsFilesRetrieveOptions
{
    /// <summary>
    /// Path relative to the repository (empty = its root).
    /// </summary>
    public string? Path { get; init; }

    /// <summary>
    /// The repository name. Absent = <c>/workspace</c> (every clone, credential
    /// files left out) for the owner; the primary clone for anyone else, or,
    /// in a scratch session, <c>/workspace</c> without its hidden paths.
    /// </summary>
    public string? Repository { get; init; }
}
