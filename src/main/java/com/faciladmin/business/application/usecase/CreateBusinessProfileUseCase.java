package com.faciladmin.business.application.usecase;

import com.faciladmin.business.application.dto.BusinessProfileDto;
import com.faciladmin.business.application.dto.CreateBusinessProfileCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface CreateBusinessProfileUseCase extends UseCase<CreateBusinessProfileCommand, BusinessProfileDto> {
}
